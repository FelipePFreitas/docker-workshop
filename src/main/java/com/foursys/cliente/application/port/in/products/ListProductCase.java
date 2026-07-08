package com.foursys.cliente.application.port.in.products;

import com.foursys.cliente.domain.model.Product;

import java.util.List;

public interface ListProductCase {
    List<Product> findAll();
}
