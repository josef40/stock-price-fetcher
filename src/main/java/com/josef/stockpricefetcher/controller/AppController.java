package com.josef.stockpricefetcher.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.josef.stockpricefetcher.service.AppService;

@RestController
@RequiredArgsConstructor
public class AppController {
    private final AppService service;

    // listens for javascript to fetch link: http://localhost:8080/stock?symbol=NVDA
    @GetMapping("/stock")
    public String getStock(@RequestParam String symbol) {
        return service.getStock(symbol);
    }
}