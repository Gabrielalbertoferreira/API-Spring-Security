package com.mania.pizzaria.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mania.pizzaria.domain.product.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
}
