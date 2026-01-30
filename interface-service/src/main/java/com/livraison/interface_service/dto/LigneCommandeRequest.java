package com.livraison.interface_service.dto;

import lombok.Data;

@Data
public class LigneCommandeRequest {
    private Long platId;
    private Integer quantite;
}