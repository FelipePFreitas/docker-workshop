package com.foursys.cliente.domain.dto;

public record AddressDTO(
    String cep,
    String state,
    String city,
    String neighborhood,
    String street,
    String service
) {}
