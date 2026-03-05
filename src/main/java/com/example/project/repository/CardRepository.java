package com.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Card;

public interface CardRepository extends JpaRepository<Card, Integer> {
   
}
