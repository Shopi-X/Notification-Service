package com.shopix.notification.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class EmailMassage {
    private String email;
    private String customerId;
    private String orderId;
    private long amount;
}
