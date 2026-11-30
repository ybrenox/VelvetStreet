package com.mycompany.velvetstreet.util;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailUtil {

    private static final String EMAIL = "velvetStreet2@gmail.com";

    public static void enviarEmail(String destinatario, String assunto,
            String texto) throws Exception {
        System.out.println("Java usado: " + System.getProperty("java.home"));
System.out.println("TrustStore configurado: " + System.getProperty("javax.net.ssl.trustStore"));
System.out.println("Java home: " + System.getProperty("java.home"));
System.out.println("TrustStore: " + System.getProperty("javax.net.ssl.trustStore"));
System.out.println("Versão Java: " + System.getProperty("java.version"));

        String senhaApp = System.getenv("VELVETSTREET_EMAIL_SENHA");

        if (senhaApp == null || senhaApp.isBlank()) {
            throw new Exception(
                    "A senha de aplicativo do Gmail não foi configurada.");
        }

        Properties propriedades = new Properties();

        propriedades.put("mail.smtp.auth", "true");
        propriedades.put("mail.smtp.starttls.enable", "true");
        propriedades.put("mail.smtp.starttls.required", "true");
        propriedades.put("mail.smtp.host", "smtp.gmail.com");
        propriedades.put("mail.smtp.port", "587");
        propriedades.put("mail.smtp.connectiontimeout", "10000");
        propriedades.put("mail.smtp.timeout", "10000");
        propriedades.put("mail.smtp.writetimeout", "10000");

        Session sessao = Session.getInstance(propriedades,
                new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(EMAIL, senhaApp);
            }
        });

        Message mensagem = new MimeMessage(sessao);

        mensagem.setFrom(new InternetAddress(EMAIL));
        mensagem.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(destinatario));

        mensagem.setSubject(assunto);
        mensagem.setText(texto);

        Transport.send(mensagem);
    }
}