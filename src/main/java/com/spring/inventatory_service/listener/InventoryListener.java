package com.spring.inventatory_service.listener;

import com.spring.inventatory_service.model.OrderEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryListener {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @KafkaListener(topics = "inventory-topic")
    public void updateInventory(OrderEvent event) {

        event.setStatus("INVENTORY_SUCCESS");

        kafkaTemplate.send("inventory-response", event);
    }
}