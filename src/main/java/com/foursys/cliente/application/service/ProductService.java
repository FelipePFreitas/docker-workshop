package com.foursys.cliente.application.service;

import com.foursys.cliente.application.port.in.products.*;
import com.foursys.cliente.application.port.out.ProductRepositoryPort;
import com.foursys.cliente.domain.dto.ProductDTO;
import com.foursys.cliente.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService implements CreateProductCase, FindProductByIdCase, UpdateProductCase, DeleteProductCase,
        ListProductCase {

    private final ProductRepositoryPort productRepositoryPort;

    @Override
    @Transactional
    public Product create(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.name());
        product.setCode(productDTO.code());
        product.setPrice(productDTO.price());
        product.setCreatedBy(productDTO.createdBy());
        product.setCreatedTime(productDTO.createdTime());

        return productRepositoryPort.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return productRepositoryPort.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    @Transactional
    public Product update(Long id, Product product) {
        Product productExist = productRepositoryPort.findById(id).orElseThrow(() -> new RuntimeException("Not found"));

        productExist.setName(product.getName());
        productExist.setCode(product.getCode());
        productExist.setPrice(product.getPrice());
        productExist.setCreatedBy(product.getCreatedBy());
        productExist.setCreatedTime(product.getCreatedTime());

        return productRepositoryPort.save(productExist);
    }


    @Override
    @Transactional
    public void delete(Long id) {
        productRepositoryPort.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepositoryPort.findAll();
    }
}