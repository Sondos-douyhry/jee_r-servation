package com.livraison.commandeservice.dto;

import lombok.Data;

@Data
public class LigneCommandeRequest {
    private Long platId;
    private Integer quantite;
}