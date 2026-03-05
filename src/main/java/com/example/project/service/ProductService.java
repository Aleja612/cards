package com.example.project.service;

import org.springframework.stereotype.Service;

import com.example.project.repository.CardRepository;
import com.example.project.repository.ProductRepository;

@Service
public class ProductService {
     private final ProductRepository productRepository;
    private final CardRepository cardRepository;
    public ProductService(ProductRepository productRepository, CardRepository cardReposiroty){
        this.productRepository= productRepository;
        this.cardRepository=cardReposiroty;
    }
   
}
