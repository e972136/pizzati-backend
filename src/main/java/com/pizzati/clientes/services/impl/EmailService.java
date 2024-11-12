package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.services.CobrosService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.io.FileNotFoundException;
/*
@Service
public class EmailService {
    private JavaMailSender mailSender;
    private final CobrosService cobrosService;

    public EmailService(JavaMailSender mailSender, CobrosService cobrosService) {
        this.mailSender = mailSender;
        this.cobrosService = cobrosService;
    }

    @Value("${report.path}")
    private String reportPath;

    @Async
    public void sendEmailWithAttachment(String to, String subject, String text, int cia, int id) throws MessagingException, JRException, FileNotFoundException {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("repuestospizzatilce@outlook.com");
        message.setTo("destinatario@example.com");
        message.setSubject("Asunto de prueba");
        message.setText("Este es un correo de prueba enviado desde Spring Boot.");

        mailSender.send(message);
        System.out.println("Correo de prueba enviado!");
    }
}
*/