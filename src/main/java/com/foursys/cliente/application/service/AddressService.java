package com.foursys.cliente.application.service;

import com.google.gson.Gson;
import org.springframework.stereotype.Service;

import com.foursys.cliente.application.port.out.AddressAPI;
import com.foursys.cliente.domain.dto.AddressDTO;

import feign.Response;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Service
public class AddressService {

    private final AddressAPI addressAPI;
    private final Gson gson;

    public AddressService(AddressAPI addressAPI) {
        this.addressAPI = addressAPI;
        this.gson = new Gson();
    }

    public AddressDTO getAddressByCEP(String cep) {
        Response response = addressAPI.getAddressByCep(cep);
        if (response.status() != 200) {
            throw new RuntimeException("Failed to fetch address for CEP: " + cep);
        }

        return convertResponseToAddressDTO(response);
    }

    private AddressDTO convertResponseToAddressDTO(Response response) {
        if (response.body() == null) {
            throw new RuntimeException("Empty response body for CEP lookup.");
        }

        try (InputStream bodyStream = response.body().asInputStream()) {
            return gson.fromJson(new InputStreamReader(bodyStream, StandardCharsets.UTF_8), AddressDTO.class);
        } catch (IOException exception) {
            throw new RuntimeException("Failed to parse address response.", exception);
        }
    }

}
