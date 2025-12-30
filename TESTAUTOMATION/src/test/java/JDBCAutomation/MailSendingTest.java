package JDBCAutomation;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.io.*;
import java.text.SimpleDateFormat;
public class MailSendingTest {


public static void main(String[] args) {
    // Local path to your Extent Report
    String reportPath = "C:/Users/akilan-18633/Desktop/WorkSpace/TESTAUTOMATION/test-output/ExtentReport.html";
    
    // Email configuration
    String host = "smtp.zoho.com";
    String port = "465"; // Try "465" if this fails
    String username = "akilan.k@zohocorp.com";
    String password = "GVVCAFdsJmf1";
    String recipients = "vishnu.aks@zohocorp.com";
    
    

    try {
        sendEmailWithReport(host, port, username, password, recipients, reportPath);
        System.out.println("Email sent successfully!");
    } catch (Exception e) {
        System.err.println("Failed to send email: " + e.getMessage());
        e.printStackTrace();
    }
}

private static void sendEmailWithReport(String host, String port, 
                                     String username, String password,
                                     String recipients, String reportPath) throws Exception {
    // SMTP configuration
    Properties props = new Properties();
    props.put("mail.smtp.host", host);
    props.put("mail.smtp.port", port);
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");
    props.put("mail.smtp.ssl.trust", host);
  
    // Timeout settings
    props.put("mail.smtp.connectiontimeout", "2000");
    props.put("mail.smtp.timeout", "2000");

    Session session = Session.getInstance(props, new Authenticator() {
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(username, password);
        }
    });

    Message message = new MimeMessage(session);
    message.setFrom(new InternetAddress(username));
    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipients));
    
    String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
    message.setSubject("Test Automation Report - " + timestamp);

    // Create the email body with both attachment and online options
    MimeBodyPart textPart = new MimeBodyPart();
    String emailBody = "Test Automation Report\n\n" +
                     "OPTION 1: VIEW ONLINE\n" +
                     "Access the report directly at: " + reportPath + "\n\n" +
                     "OPTION 2: DOWNLOAD ATTACHMENT\n" +
                     "1. Download the attached ZIP file\n" +
                     "2. Extract the HTML file\n" +
                     "3. Right-click → Open With → Web Browser\n" +
                     "4. Allow blocked content if prompted\n\n" +
                     "Report generated on: " + timestamp;
    
    textPart.setText(emailBody);

    // Create ZIP attachment
    String zipPath = reportPath.replace(".html", ".zip");
    zipFile(reportPath, zipPath);
    
    MimeBodyPart attachmentPart = new MimeBodyPart();
    File zipFile = new File(zipPath);
    if (!zipFile.exists()) {
        throw new FileNotFoundException("ZIP file not created at: " + zipPath);
    }
    attachmentPart.attachFile(zipFile);

    // Combine parts
    Multipart multipart = new MimeMultipart();
    multipart.addBodyPart(textPart);
    multipart.addBodyPart(attachmentPart);
    message.setContent(multipart);

    Transport.send(message);
    
    // Clean up the temporary ZIP file
    zipFile.delete();
}

private static void zipFile(String filePath, String zipPath) throws IOException {
    byte[] buffer = new byte[1024];
    try (FileOutputStream fos = new FileOutputStream(zipPath);
         ZipOutputStream zos = new ZipOutputStream(fos);
         FileInputStream fis = new FileInputStream(filePath)) {
        
        ZipEntry ze = new ZipEntry(new File(filePath).getName());
        zos.putNextEntry(ze);
        
        int len;
        while ((len = fis.read(buffer)) > 0) {
            zos.write(buffer, 0, len);
        }
        zos.closeEntry();
    }
}
}