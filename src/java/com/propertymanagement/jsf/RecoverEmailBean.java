package com.propertymanagement.jsf;

import com.propertymanagement.entities.User;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

/**
 *
 * @author Sagar
 */
@Named(value = "recoverMail")
@RequestScoped
public class RecoverEmailBean {
    private User user = new User();
    private String verificationCode;
    
    public void createRecoveryCode(){
        // Generate a random verification code
        verificationCode = String.valueOf(new Random().nextInt(999999));
        
        // Simulate sending email using a fake SMTP server
        sendEmail(user.getEmail(), verificationCode);
    }
    
    private String sendEmail(String emailAddr, String verificationCode) {
        // Set up properties for the SMTP server
        Properties props = new Properties();
        props.put("mail.smtp.host", "localhost");
        props.put("mail.smtp.port", "25");
        // Create a session with no authentication
        Session session = Session.getInstance(props);

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("CENTRE@glassfish.com"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailAddr));
            message.setSubject("The Recovery Code");
            
            // Format the email content
            SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss Z (z)");
            String currentDate = dateFormat.format(new Date());

            String emailContent = String.format("""
                                                    %s
                                                Date: %s
                                                From: CENTRE@glassfish.com
                                                To: %s
                                                Message-ID: <unique-message-id@example.com>
                                                Subject: The Recovery Code
                                                MIME-Version: 1.0
                                                Content-Type: text/plain; charset=us-ascii
                                                Content-Transfer-Encoding: 7bit
                                                
                                                The Recovery Code: %s""",
                currentDate,
                currentDate,
                emailAddr,
                verificationCode
            );
            
            message.setText(emailContent);
            Transport.send(message);

            System.out.println("Verification email sent to " + emailAddr);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
        return "recoverAccount.xhtml";
    }
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
    /**
     * Creates a new instance of RecoverEmailBean
     */
    public RecoverEmailBean() {
    }
    
}
