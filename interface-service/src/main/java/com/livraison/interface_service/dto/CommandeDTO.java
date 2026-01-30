package com.livraison.interface_service.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CommandeDTO {
    private Long id;
    private String clientNom;
    private Long restaurantId;
    private String adresseLivraison;
    private String statut;
    private Double montantTotal;
    private LocalDateTime dateCommande;
    private List<LigneCommandeDTO> lignes;
}