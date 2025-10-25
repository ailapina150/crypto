package com.example.crypto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CryptoPriceResponse {
    private Long id;
    private String currency;
    private BigDecimal priceUsd;
    private LocalDateTime timestamp;
    private LocalDateTime createdAt;
}
