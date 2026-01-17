package com.shopix.notification.dto;

public record EmailRequest(String to, String subject, String body) {}
