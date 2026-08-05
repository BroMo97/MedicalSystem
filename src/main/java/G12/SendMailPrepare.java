package G12;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.*;
import java.util.Properties;

/**
 * This class is used for creating and sending an email.
 */
public class SendMailPrepare {

    SendMailPrepare(String to, String username, String lname, String date, String time, String doctor, int mail) {

        // 0 = verification || 1 = cancel || 2 = shift || 3 = appointment confirmation
        String subject = "";
        String body = "";

        String host = "smtp.gmail.com";

        Properties props = System.getProperties();

        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.ssl.trust", host);
        // GMail user name (just the part before "@gmail.com")
        String from = "e.health069";
        props.put("mail.smtp.user", from);
        // GMail password
        String pass = "FraUas_069";
        props.put("mail.smtp.password", pass);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");


        Session session = Session.getDefaultInstance(props);
        MimeMessage message = new MimeMessage(session);

        if (mail == 0) {

            subject = "Confirmation of Account Registration | E-Health Consulting";
            body = "Dear " + lname + ",\nthank you for creating a new account to access E-Health Consulting."
                    + " Your Username is: " + username + "\n\nKind regards from E-Health Consulting!";
        }
        if (mail == 1) {

            subject = "Appointment Canceling | E-Health Consulting";
            body = "Dear " + lname + ",\n\nwith this mail we are confirm your appointment canceling." + "\nKind regards from E-Health Consulting!";
        }
        if (mail == 2) {

            subject = "Appointment Shifting | E-Health Consulting";
            body = "Dear " + lname + ",\n\nwith this mail we are confirm your appointment shifting." + "\nYour new appointment is at the " + date + " " + time + " with " + doctor + "\n\nKind regards from E-Health Consulting!";
        }
        if(mail == 3){

            subject = "Appointment Confirmation | E-Health Consulting";
            body = "Dear " + lname + ",\n\nwith this mail we are confirm your appointment creation." + "\nYour appointment is at the " + date + " " + time + " with " + doctor + "\n\nKind regards from E-Health Consulting!";
        }

        try {


            message.setFrom(new InternetAddress(from));
            InternetAddress toAddress = new InternetAddress(to);
            message.addRecipient(Message.RecipientType.TO, toAddress);

            message.setSubject(subject);
            message.setText(body);

            Transport transport = session.getTransport("smtp");

            transport.connect(host, from, pass);
            transport.sendMessage(message, message.getRecipients(Message.RecipientType.TO));
            transport.close();

        } catch (MessagingException e) {

            e.printStackTrace();

        }

    }
}