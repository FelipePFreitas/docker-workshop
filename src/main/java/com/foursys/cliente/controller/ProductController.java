package com.foursys.cliente.controller;

import com.foursys.cliente.application.port.in.products.*;
import com.foursys.cliente.domain.dto.ProductDTO;
import com.foursys.cliente.domain.model.Product;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {
    private final DeleteProductCase deleteProductCase;
    private final UpdateProductCase updateProductCase;
    private final FindProductByIdCase findProductByIdCase;
    private final CreateProductCase createProductCase;
    private final ListProductCase listProductCase;

    @PostMapping
    public ResponseEntity<@NonNull Product> createProduct(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(createProductCase.create(productDTO));
    }

    @GetMapping
    public ResponseEntity<@NonNull List<Product>> listProducts() {
        return ResponseEntity.ok(listProductCase.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NonNull Product> findById(@PathVariable Long id) {
        return ResponseEntity.ok(findProductByIdCase.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<@NonNull Product> update(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(updateProductCase.update(id, product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<@NonNull Map<String, String>> delete(@PathVariable Long id) {
        deleteProductCase.delete(id);
        Map<String, String> response = Map.of("message", "Product deleted successfully");
        return ResponseEntity.ok(response);
    }
}
