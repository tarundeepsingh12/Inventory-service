package com.spring.inventatory_service.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {

    private String orderId;
    private String status;
}
