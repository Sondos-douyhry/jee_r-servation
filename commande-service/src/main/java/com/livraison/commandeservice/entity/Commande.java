package com.livraison.commandeservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientNom;
    private Long restaurantId;
    private Double montantTotal;
    private String statut; // EN_PREPARATION, EN_LIVRAISON, LIVREE, ANNULEE
    private String adresseLivraison;
    private LocalDateTime dateCommande;
    private Long livreurId;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    private List<LigneCommande> lignes;

    @PrePersist
    public void prePersist() {
        if (dateCommande == null) {
            dateCommande = LocalDateTime.now();
        }
        if (statut == null) {
            statut = "EN_PREPARATION";
        }
    }
}