package com.ems.util;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class EmailUtil {
    private static final Properties MAIL_PROPS = new Properties();
    private static final Properties CONFIG = new Properties();

    static {
        try (InputStream in = EmailUtil.class.getClassLoader().getResourceAsStream("mail.properties")) {
            if (in != null) {
                CONFIG.load(in);
            }
        } catch (IOException e) {
            System.err.println("Could not load mail.properties: " + e.getMessage());
        }
    }

    private EmailUtil() {
    }

    public static void sendNotification(String to, String subject, String body) {
        String host = CONFIG.getProperty("mail.smtp.host", "smtp.gmail.com");
        String port = CONFIG.getProperty("mail.smtp.port", "587");
        String username = CONFIG.getProperty("mail.username", "");
        String password = CONFIG.getProperty("mail.password", "");

        if (username.isBlank() || password.isBlank()) {
            System.err.println("Email skipped: configure mail.username and mail.password in mail.properties");
            return;
        }

        MAIL_PROPS.put("mail.smtp.auth", "true");
        MAIL_PROPS.put("mail.smtp.starttls.enable", "true");
        MAIL_PROPS.put("mail.smtp.host", host);
        MAIL_PROPS.put("mail.smtp.port", port);

        Session session = Session.getInstance(MAIL_PROPS, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(body);
            Transport.send(message);
        } catch (MessagingException e) {
            System.err.println("Email failed: " + e.getMessage());
        }
    }
}
