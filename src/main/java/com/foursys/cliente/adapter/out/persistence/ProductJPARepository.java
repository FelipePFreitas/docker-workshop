package com.foursys.cliente.adapter.out.persistence;

import com.foursys.cliente.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJPARepository extends JpaRepository <Product, Long>{
}
