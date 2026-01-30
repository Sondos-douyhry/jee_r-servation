package com.livraison.interface_service.dto;

import lombok.Data;

@Data
public class PlatDTO {
    private Long id;
    private String nom;
    private String description;
    private Double prix;
    private String categorie;
    private Boolean disponible;
}