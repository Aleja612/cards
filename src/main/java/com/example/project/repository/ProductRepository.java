package com.example.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Card;
import com.example.project.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{
     List<Card> findByIdProduct(Integer productId);
     List<Card> findByIdCard(Integer cardId);
}
