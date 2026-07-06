package com.foursys.cliente.config;

import com.foursys.cliente.application.port.out.AddressAPI;
import feign.Feign;
import feign.gson.GsonDecoder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public AddressAPI addressAPI(@Value("${address-service.url}") String addressServiceUrl) {
        return Feign.builder()
                .decoder(new GsonDecoder())
                .target(AddressAPI.class, addressServiceUrl);
    }
}
