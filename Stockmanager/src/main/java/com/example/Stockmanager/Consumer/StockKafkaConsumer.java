package com.example.Stockmanager.Consumer;

import com.example.Stockmanager.DTO.Commande_Event;
import com.example.Stockmanager.Service.StockService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
@Component
public class StockKafkaConsumer {

    final StockService stockService;
@Autowired
    public StockKafkaConsumer(StockService stockService) {
        this.stockService = stockService;
    }

    @KafkaListener(topics = "order-topic", groupId = "stock-group")
    public void consume(Commande_Event event) {
        System.out.println("Événement reçu : produitId=" + event.getProduitId() +
                ", quantite=" + event.getQuantite());

        stockService.updateStock(event.getProduitId(), event.getQuantite());
    }
}
