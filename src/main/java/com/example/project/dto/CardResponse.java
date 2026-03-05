package com.example.project.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class CardResponse {
    private Integer cardId;
    private Integer cardNumber;
    private String status;
    private Date expiresAt;
    private Double balance;
    private String currency;

}
