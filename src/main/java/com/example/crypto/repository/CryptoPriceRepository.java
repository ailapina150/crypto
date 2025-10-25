package com.example.crypto.repository;

import com.example.crypto.model.CryptoPrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CryptoPriceRepository extends JpaRepository<CryptoPrice, Long> {
    List<CryptoPrice> findByCurrencyOrderByTimestampDesc(String currency);
}
