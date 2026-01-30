package com.livraison.commandeservice.dto;

import lombok.Data;

@Data
public class PlatDTO {
    private Long id;
    private String nom;
    private Double prix;
    private Boolean disponible;
}