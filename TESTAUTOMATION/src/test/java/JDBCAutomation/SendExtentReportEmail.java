package JDBCAutomation;

import java.util.Properties;

import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

public class SendExtentReportEmail {
	
	 public static void sendReport(String toEmail, String subject, String body, String reportPath) {
	        // Sender's email ID and password
	        final String fromEmail = "k.akilan1999@gmail.com";
	        final String password = "9698734408"; // Use app-specific password for Gmail

	        Properties properties = new Properties();
	        properties.put("mail.smtp.host", "smtp.gmail.com");
	        properties.put("mail.smtp.port", "587");  // Change to 587 for TLS
	        properties.put("mail.smtp.auth", "true");
	        properties.put("mail.smtp.socketFactory.port", "465");
	        properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
	        properties.put("mail.smtp.starttls.enable", "true");  // For TLS

	        // Optional: Set connection timeout values
	        properties.put("mail.smtp.connectiontimeout", "5000");
	        properties.put("mail.smtp.timeout", "5000");
	        properties.put("mail.smtp.writetimeout", "5000");

	        Session session = Session.getInstance(properties, new Authenticator() {
	            protected PasswordAuthentication getPasswordAuthentication() {
	                return new PasswordAuthentication(fromEmail , password);  // Use App password if 2FA is enabled
	            }
	        });

	        try {
	            // Create a default MimeMessage object
	            Message message = new MimeMessage(session);

	            // Set the 'from' and 'to' fields
	            message.setFrom(new InternetAddress(fromEmail));
	            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));

	            // Set email subject and body
	            message.setSubject(subject);

	            // Create a multipurpose part (email body + attachment)
	            MimeBodyPart messageBodyPart = new MimeBodyPart();
	            messageBodyPart.setText(body);

	            // Create the attachment part for the report
	            MimeBodyPart attachmentBodyPart = new MimeBodyPart();
	            DataSource source = new FileDataSource(reportPath);
	            attachmentBodyPart.setDataHandler(new DataHandler(source));
	            attachmentBodyPart.setFileName("ExtentHTMLReport.html");  // Set file name as per your report

	            // Combine the message body and attachment into a multipart
	            Multipart multipart = new MimeMultipart();
	            multipart.addBodyPart(messageBodyPart);
	            multipart.addBodyPart(attachmentBodyPart);

	            // Set the email content to the multipart object
	            message.setContent(multipart);

	            // Send the email
	            Transport.send(message);

	            System.out.println("Email sent successfully with the report!");

	        } catch (MessagingException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void main(String[] args) {
	        // Send email with the generated Extent report
	        String toEmail = "akilanakshu@gmail.con";
	        String subject = "Automated Test Report";
	        String body = "Please find the attached Extent Report for the test execution.";
	        String reportPath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\ExtentReport\\ExtentHTMLReport.html";  // Replace with your report path

	        sendReport(toEmail, subject, body, reportPath);
	    }
	

}
