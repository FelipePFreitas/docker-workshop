package com.foursys.cliente.application.port.in.products;

import com.foursys.cliente.domain.model.Product;

import java.util.Optional;

public interface FindProductByIdCase {
    Product findById(Long id);
}
