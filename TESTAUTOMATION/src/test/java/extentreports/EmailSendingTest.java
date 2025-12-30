package extentreports;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;

public class EmailSendingTest {

    public static void main(String[] args) {
        // Load properties from config file
        Properties config = new Properties();
        try (InputStream input = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/mail.properties")) {
            config.load(input);
        } catch (IOException e) {
            System.err.println("❌ Error loading config.properties file");
            e.printStackTrace();
            return;
        }

        // SMTP configuration from properties file
        Properties smtpProps = new Properties();
        smtpProps.setProperty("mail.smtp.host", config.getProperty("mail.smtp.host"));
        smtpProps.setProperty("mail.smtp.port", config.getProperty("mail.smtp.port"));
        smtpProps.setProperty("mail.smtp.auth", config.getProperty("mail.smtp.auth"));
        smtpProps.setProperty("mail.smtp.starttls.enable", config.getProperty("mail.smtp.starttls.enable"));
        smtpProps.setProperty("mail.smtp.ssl.trust", config.getProperty("mail.smtp.ssl.trust"));

        // Email configuration from properties file
        String fromRecipient = config.getProperty("mail.username");
        String toRecipient = config.getProperty("mail.to");
        System.out.println(toRecipient);
        String smtpPassword = config.getProperty("mail.password");
        
        if (smtpPassword == null || smtpPassword.isEmpty()) {
            System.err.println("❌ SMTP password not found in config file");
            return;
        }

        // Hardcoded paths (as in original code)
        String htmlReportPath = "C:/Users/akilan-18633/Desktop/WorkSpace/TestAutomationFramework/ExtentReport/extent-report.html";
        String pdfPath = "C:/Users/akilan-18633/Desktop/WorkSpace/TestAutomationFramework/ExtentReport/extent-report.pdf";

        // Step 1: Convert HTML to PDF with HTML preprocessing
        System.out.println("⏳ Converting HTML report to PDF...");
        try {
            // Parse and clean HTML using Jsoup
            Document doc = Jsoup.parse(new File(htmlReportPath), "UTF-8", htmlReportPath, Parser.xmlParser());
            doc.outputSettings().syntax(Document.OutputSettings.Syntax.xml);
            
            try (OutputStream os = new FileOutputStream(pdfPath)) {
                PdfRendererBuilder builder = new PdfRendererBuilder();
                builder.useFastMode();
                builder.withHtmlContent(doc.html(), new File(htmlReportPath).toURI().toString());
                builder.toStream(os);
                builder.run();
                System.out.println("✅ PDF generated successfully at: " + pdfPath);
            }
        } catch (IOException e) {
            System.err.println("❌ File error during HTML to PDF conversion:");
            e.printStackTrace();
            return;
        } catch (Exception e) {
            System.err.println("❌ Failed to convert HTML to PDF:");
            e.printStackTrace();
            return;
        }

        // Step 2: Send email with attachment
        System.out.println("⏳ Preparing email with PDF attachment...");
        Session session = Session.getInstance(smtpProps, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromRecipient, smtpPassword);
            }
        });

        try {
            File attachmentFile = new File(pdfPath);
            if (!attachmentFile.exists()) {
                System.err.println("❌ PDF file not found: " + pdfPath);
                return;
            }

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromRecipient));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toRecipient));
            message.setSubject("Cucumber Test Report - Automated");

            // Create email parts
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Hi,\n\nPlease find the attached Cucumber Test Report (PDF).\n\nRegards,\nTest Automation Bot");

            MimeBodyPart attachmentPart = new MimeBodyPart();
            attachmentPart.attachFile(attachmentFile);

            // Combine parts
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachmentPart);
            message.setContent(multipart);

            // Send email
            Transport.send(message);
            System.out.println("📧 Email sent successfully to: " + toRecipient);

        } catch (AuthenticationFailedException e) {
            System.err.println("❌ SMTP authentication failed. Please check credentials.");
            e.printStackTrace();
        } catch (MessagingException e) {
            System.err.println("❌ Email sending error:");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("❌ Attachment file error:");
            e.printStackTrace();
        } finally {
            // Clean up - delete the temporary PDF file
            try {
                File pdfFile = new File(pdfPath);
                if (pdfFile.exists()) {
                    if (pdfFile.delete()) {
                        System.out.println("🧹 Temporary PDF file deleted.");
                    } else {
                        System.err.println("⚠️ Could not delete temporary PDF file.");
                    }
                }
            } catch (SecurityException e) {
                System.err.println("⚠️ Security exception while deleting PDF file:");
                e.printStackTrace();
            }
        }
    }
}