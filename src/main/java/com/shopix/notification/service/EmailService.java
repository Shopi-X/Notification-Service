package com.shopix.notification.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	private final JavaMailSender mailSender;
	private final String fromAddress;

	public EmailService(JavaMailSender mailSender, @Value("${spring.mail.username}") String fromAddress) {
		this.mailSender = mailSender;
		this.fromAddress = fromAddress;
	}

	public void sendSimpleEmail(String to, String subject, String body) {
		if (to == null || to.isBlank()) {
			throw new IllegalArgumentException("Recipient email is required.");
		}
		if (subject == null || subject.isBlank()) {
			throw new IllegalArgumentException("Email subject is required.");
		}
		if (body == null || body.isBlank()) {
			throw new IllegalArgumentException("Email body is required.");
		}

		SimpleMailMessage message = new SimpleMailMessage();
		message.setFrom(fromAddress);
		message.setTo(to);
		message.setSubject(subject);
		message.setText(body);
		mailSender.send(message);
	}
}
