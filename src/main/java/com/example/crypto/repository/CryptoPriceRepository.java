package com.example.crypto.repository;

import com.example.crypto.model.CryptoPrice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CryptoPriceRepository extends JpaRepository<CryptoPrice, Long> {
    List<CryptoPrice> findByCurrencyOrderByTimestampDesc(String currency);
    Page<CryptoPrice> findByCurrencyOrderByTimestampDesc(String currency, Pageable pageable);
}
