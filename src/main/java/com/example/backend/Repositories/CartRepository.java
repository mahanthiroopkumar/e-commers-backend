package com.example.backend.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.Entites.Cart;
import com.example.backend.Entites.Products;

import java.util.List;
import java.util.Optional;


@Repository
public interface CartRepository extends JpaRepository<Cart,Integer> {
     List<Cart> findByUsername(String username);
     Optional<Cart> findByProductsAndUsername(Products products, String username);
     void deleteAllByUsername(String username);
}
