package com.livraison.interface_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class CommandeRequest {
    private String clientNom;
    private Long restaurantId;
    private String adresseLivraison;
    private List<LigneCommandeRequest> lignes;
}