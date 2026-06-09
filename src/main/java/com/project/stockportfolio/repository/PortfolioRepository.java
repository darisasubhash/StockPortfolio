package com.project.stockportfolio.repository;

import com.project.stockportfolio.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    List<Portfolio> findByUserId(Long userId);

    List<Portfolio> findByStockSymbol(String stockSymbol);

    @Query("SELECT DISTINCT UPPER(p.stockSymbol) FROM Portfolio p")
    List<String> findDistinctStockSymbols();
}