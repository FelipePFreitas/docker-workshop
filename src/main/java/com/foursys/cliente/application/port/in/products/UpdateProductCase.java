package com.foursys.cliente.application.port.in.products;

import com.foursys.cliente.domain.model.Product;

public interface UpdateProductCase {
    Product update(Long id, Product product);
}
