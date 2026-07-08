package com.foursys.cliente.adapter.out.persistence;

import com.foursys.cliente.application.port.out.ProductRepositoryPort;
import com.foursys.cliente.domain.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductRepository implements ProductRepositoryPort {

    private final ProductJPARepository productJPARepository;

    public ProductRepository(ProductJPARepository productJPARepository) {
        this.productJPARepository = productJPARepository;
    }

    @Override
    public Product save(Product product) {
        return productJPARepository.save(product);
    }

    @Override
    public List<Product> findAll() {
        return productJPARepository.findAll();
    }

    @Override
    public Optional <Product> findById(Long id) {
        return productJPARepository.findById(id);
    }


    @Override
    public void deleteById(Long id) {

        Product product = productJPARepository.findById(id).orElseThrow(() -> new RuntimeException("Product não encontrado"));

        productJPARepository.deleteById(id);


    }
}
