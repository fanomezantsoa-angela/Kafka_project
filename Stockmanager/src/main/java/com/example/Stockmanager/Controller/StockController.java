package com.example.Stockmanager.Controller;

import com.example.Stockmanager.Entity.Stock;
import com.example.Stockmanager.Repo.StockRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Controller
public class StockController {
    @Autowired
    private StockRepo stockRepository;

    @GetMapping("/stocks")
    public String listeStocks(Model model) {
        List<Stock> stocks = stockRepository.findAll();
        model.addAttribute("stocks", stocks);
        return "stocks";
    }

    @PostMapping("/ajouterStock")
    public String ajouterStock(@RequestParam Long produitId, @RequestParam int quantite) {
        Stock stock = new Stock(produitId, quantite);
        stockRepository.save(stock);
        return "redirect:/stocks";
    }
}

