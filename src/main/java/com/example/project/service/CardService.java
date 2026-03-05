package com.example.project.service;

import org.springframework.stereotype.Service;


import com.example.project.dto.CardRequest;
import com.example.project.dto.CardResponse;
import com.example.project.repository.CardRepository;
import com.example.project.repository.ProductRepository;

@Service
public class CardService {
    private final ProductRepository productRepository;
    private final CardRepository cardRepository;
    public CardService(ProductRepository productRepository, CardRepository cardReposiroty){
        this.productRepository= productRepository;
        this.cardRepository=cardReposiroty;
    }

    public CardResponse createCard (CardRequest card){

    }
    public CardResponse activeCard (CardRequest cardId){
        
    }
    public CardResponse blockCard(CardRequest cardId){

    }

    public CardResponse getById(Long cardId, CardRequest card){
        CardResponse card= getById(cardId);
        card.setCardId(cardId);
        card.setCardNumber(cardNumber);
        card.setStatus(status);
        
        card.setBalance(balance);
    }
}
