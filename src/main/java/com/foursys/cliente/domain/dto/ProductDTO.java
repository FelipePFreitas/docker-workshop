package com.foursys.cliente.domain.dto;

import java.math.BigDecimal;

public record ProductDTO(String name,

                         String code,

                         BigDecimal price,

                         String createdBy,

                         String createdTime) {
}
