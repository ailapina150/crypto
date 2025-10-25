package com.example.crypto.service;

import com.example.crypto.mapper.CryptoMapper;
import com.example.crypto.repository.CryptoPriceRepository;
import com.example.crypto.response.CryptoPriceResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CryptoDataService {
    private final CryptoPriceRepository repository;
    private final CryptoMapper mapper;

    public List<CryptoPriceResponse> getAllPrices() {
        return mapper.toResponses(repository.findAll());
    }

}
