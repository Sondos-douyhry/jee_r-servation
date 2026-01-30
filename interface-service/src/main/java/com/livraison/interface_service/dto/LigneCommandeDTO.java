package com.livraison.interface_service.dto;

import lombok.Data;

@Data
public class LigneCommandeDTO {
    private Long id;
    private Long platId;
    private String platNom;
    private Integer quantite;
    private Double prixUnitaire;
}