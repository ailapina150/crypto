package com.example.crypto.mapper;

import com.example.crypto.model.CryptoPrice;
import com.example.crypto.response.CryptoPriceResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CryptoMapper {
    List<CryptoPriceResponse> toResponses(List<CryptoPrice> cryptoPrices);
}
