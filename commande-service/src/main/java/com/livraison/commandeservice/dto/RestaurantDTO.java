package com.livraison.commandeservice.dto;

import lombok.Data;

@Data
public class RestaurantDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String statut;
}
