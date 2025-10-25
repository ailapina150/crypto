package com.example.crypto.controller;

import com.example.crypto.response.CryptoPriceResponse;
import com.example.crypto.service.CryptoDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/")
public class CryptoPriceController {

    private final CryptoDataService cryptoDataService;

    @GetMapping
    public ResponseEntity<List<CryptoPriceResponse>> getAllPrices() {
        return ResponseEntity.ok(cryptoDataService.getAllPrices());
    }
}
