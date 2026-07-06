package com.foursys.cliente.controller;
import com.foursys.cliente.application.service.AddressService;
import com.foursys.cliente.domain.dto.AddressDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<AddressDTO> getAddressByCEP(@PathVariable String cep){
        return ResponseEntity.ok(addressService.getAddressByCEP(cep));
    }
}
