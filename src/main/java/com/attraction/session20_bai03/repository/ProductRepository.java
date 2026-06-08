package com.attraction.session20_bai03.repository;

import com.attraction.session20_bai03.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}