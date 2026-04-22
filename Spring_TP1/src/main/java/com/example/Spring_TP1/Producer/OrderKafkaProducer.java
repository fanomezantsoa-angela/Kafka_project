package com.example.Spring_TP1.Producer;
import com.example.Spring_TP1.DTO.Commande_Event;
import org.springframework.stereotype.Service;
import org.springframework.kafka.core.KafkaTemplate;
@Service
public class OrderKafkaProducer {

    private final KafkaTemplate<String, Commande_Event> kafkaTemplate;

    public OrderKafkaProducer(KafkaTemplate<String, Commande_Event> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderValidated(Commande_Event event) {
        kafkaTemplate.send("order-topic", event);
    }
}
