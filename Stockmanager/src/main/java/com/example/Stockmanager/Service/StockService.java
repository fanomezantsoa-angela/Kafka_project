package com.example.Stockmanager.Service;

import com.example.Stockmanager.Entity.Stock;
import com.example.Stockmanager.Repo.StockRepo;
import org.springframework.stereotype.Service;

@Service
public class StockService {
    private final StockRepo stockRepository;

    public StockService(StockRepo stockRepository) {
        this.stockRepository = stockRepository;
    }

    public void updateStock(Long produitId, int quantite) {
        Stock stock = stockRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit introuvable dans le stock"));

        int newQuantite = stock.getQuantite() - quantite;
        if (newQuantite < 0) newQuantite = 0;

        stock.setQuantite(newQuantite);
        stockRepository.save(stock);

        System.out.println("Stock mis à jour : produitId=" + produitId + ", quantite=" + newQuantite);
    }
}
