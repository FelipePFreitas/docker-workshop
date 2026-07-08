package com.foursys.cliente.application.port.in.products;

import com.foursys.cliente.domain.dto.ProductDTO;
import com.foursys.cliente.domain.model.Product;

public interface CreateProductCase {
    Product create(ProductDTO productDTO);
}
