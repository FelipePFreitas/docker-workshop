package com.foursys.cliente.domain.dto;

public record ClientUserDTO(
    String name,
    String email,
    String phone,
    String cep
) {}
