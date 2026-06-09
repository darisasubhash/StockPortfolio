package com.project.stockportfolio.controller;

import com.project.stockportfolio.dto.AlertDTO;
import com.project.stockportfolio.dto.AlertRequest;
import com.project.stockportfolio.service.AlertService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
@Tag(name = "Alert APIs")
@RequiredArgsConstructor
@Slf4j
public class AlertController {

    private final AlertService alertService;

    @PostMapping()
    @Operation(summary = "Create Alert", description = "Creates stock price alert")
    public AlertDTO createAlert(@Valid @RequestBody AlertRequest request) {
        log.info("Create alert API called");

        return alertService.createAlert(request);
    }

    @GetMapping("/my")
    @Operation(summary = "Get My Alerts", description = "Returns all alerts for logged-in user")
    public List<AlertDTO> getMyAlerts() {

        return alertService.getMyAlerts();
    }

    @DeleteMapping("/{alertId}")
    @Operation(summary = "Delete Alert", description = "Deletes an alert")
    public String deleteAlert(@PathVariable Long alertId) {

        alertService.deleteAlert(alertId);

        return "Alert Deleted Successfully";
    }
}
