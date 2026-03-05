package com.example.project.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.dto.CardRequest;
import com.example.project.dto.CardResponse;
import com.example.project.service.CardService;



@RestController
@RequestMapping("/cards")
public class CardController {
    private final CardService cardService;
    public CardController(CardService cardService){
        this.cardService=cardService;
    }
    @PostMapping
    public ResponseEntity<CardResponse> create(@RequestBody CardRequest card){
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(cardService.createCard(card));
    }
    @PostMapping{"/{cardId}/activate"}
    public ResponseEntity<


}
