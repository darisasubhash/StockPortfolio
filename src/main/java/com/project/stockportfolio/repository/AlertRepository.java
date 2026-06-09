package com.project.stockportfolio.repository;

import com.project.stockportfolio.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByUserId(Long userId);

    List<Alert> findByStockSymbol(String stockSymbol);
}
