package org.example.firstrestapi.repository;

import org.example.firstrestapi.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}