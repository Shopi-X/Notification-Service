package com.shopix.notification.controller;

import com.shopix.notification.dto.EmailRequest;
import com.shopix.notification.service.EmailService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications/email")
public class EmailController {
	private final EmailService emailService;

	public EmailController(EmailService emailService) {
		this.emailService = emailService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.ACCEPTED)
	public void sendEmail(@RequestBody EmailRequest request) {
		emailService.sendSimpleEmail(request.to(), request.subject(), request.body());
	}
}
