package com.spring.mail;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;

import com.spring.bean.FeedbackForm;

@SuppressWarnings("deprecation")
public class MailMail{  
    
	public void sendNotification(String to,String user,String pwd)throws Exception{
		
		final String username = "intrusiondetectionco@gmail.com"; 
		final String password = "M9099748693h";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
          new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
          });

        try {

        	System.out.println(to);
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("intrusiondetectionco@gmail.com"));
            message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(to));
            message.setSubject("Password Recovery");
            message.setText("Dear "+user+","
                + "\n\n Your new Password is " + pwd);

            Transport.send(message);

            System.out.println("Done");

        } 

        catch (MessagingException e) 
        {
        	e.printStackTrace();
            System.out.println("Username or Password are incorrect ... exiting !");
        }  
    	      
    }

	public void sendFeedback(FeedbackForm feedbackForm) {
		
		final String username = "intrusiondetectionco@gmail.com"; 
		final String password = "M9099748693h";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
          new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
          });

        try {
        
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("intrusiondetectionco@gmail.com"));
            message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse("intrusiondetectionco@gmail.com"));
            message.setSubject("FeedBack Msg");
            message.setText("Dear Admin,"
                + "\n\n Feedback Received From :  " + feedbackForm.getEname()
                + "\n Sender's Email  :  " + feedbackForm.getEmail()
                + "\n Sender's Contact  :  " + feedbackForm.getEcontact()
                + "\n Comment  :  " + feedbackForm.getComment());

            Transport.send(message);

        } 

        catch (MessagingException e) 
        {
        	e.printStackTrace();
            System.out.println("Username or Password are incorrect ... exiting !");
        }  
		
	}
}  
