package com.example.Stockmanager.Repo;


import com.example.Stockmanager.Entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepo  extends JpaRepository<Stock, Long> {
}
