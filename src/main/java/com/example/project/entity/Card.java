package com.example.project.entity;

import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="cards")
@Setter
@Getter
public class Card {
    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private Integer cardId;
    private Integer cardNumber;
    private String holderName;
    private LocalDateTime issuedAt;
    private Date expiresAt;
    private String status;
    private Date blockedAt;
    private String blockedReason;
    private Double balance;
    private final String currency="USD";

    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;
}
