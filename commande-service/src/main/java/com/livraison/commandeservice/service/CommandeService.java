package com.livraison.commandeservice.service;

import com.livraison.commandeservice.client.RestaurantClient;
import com.livraison.commandeservice.dto.*;
import com.livraison.commandeservice.entity.Commande;
import com.livraison.commandeservice.entity.LigneCommande;
import com.livraison.commandeservice.entity.Livreur;
import com.livraison.commandeservice.repository.CommandeRepository;
import com.livraison.commandeservice.repository.LivreurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private LivreurRepository livreurRepository;

    @Autowired
    private RestaurantClient restaurantClient;

    @Value("${mes-config-ms.commandes-last:10}")
    private int commandesLastDays;

    /* ==========================
       READ
       ========================== */

    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    public Optional<Commande> getCommandeById(Long id) {
        return commandeRepository.findById(id);
    }

    public List<Commande> getCommandesRecentes() {
        LocalDateTime dateLimit = LocalDateTime.now().minusDays(commandesLastDays);
        return commandeRepository.findByDateCommandeAfter(dateLimit);
    }

    /* ==========================
       CREATE
       ========================== */

    public Commande createCommande(CommandeRequest request) {

        // Vérifier restaurant
        RestaurantDTO restaurant =
                restaurantClient.getRestaurantById(request.getRestaurantId());

        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }

        Commande commande = new Commande();
        commande.setClientNom(request.getClientNom());
        commande.setRestaurantId(request.getRestaurantId());
        commande.setAdresseLivraison(request.getAdresseLivraison());
        commande.setStatut("EN_ATTENTE");
        commande.setDateCommande(LocalDateTime.now());

        double montantTotal = 0.0;
        List<LigneCommande> lignes = new ArrayList<>();

        for (LigneCommandeRequest ligneReq : request.getLignes()) {

            PlatDTO plat =
                    restaurantClient.getPlatById(ligneReq.getPlatId());

            if (plat == null || !plat.getDisponible()) {
                throw new RuntimeException(
                        "Plat not available : " + ligneReq.getPlatId());
            }

            LigneCommande ligne = new LigneCommande();
            ligne.setPlatId(plat.getId());
            ligne.setPlatNom(plat.getNom());
            ligne.setQuantite(ligneReq.getQuantite());
            ligne.setPrixUnitaire(plat.getPrix());
            ligne.setCommande(commande);

            montantTotal += plat.getPrix() * ligneReq.getQuantite();
            lignes.add(ligne);
        }

        commande.setLignes(lignes);
        commande.setMontantTotal(montantTotal);

        // Affecter un livreur disponible
        List<Livreur> livreursDisponibles =
                livreurRepository.findByStatut("DISPONIBLE");

        if (!livreursDisponibles.isEmpty()) {
            Livreur livreur = livreursDisponibles.get(0);
            commande.setLivreurId(livreur.getId());
            livreur.setStatut("OCCUPE");
            livreurRepository.save(livreur);
        }

        return commandeRepository.save(commande);
    }

    /* ==========================
       UPDATE COMPLET
       ========================== */

    public Commande updateCommande(Long id, CommandeRequest request) {

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found"));

        RestaurantDTO restaurant =
                restaurantClient.getRestaurantById(request.getRestaurantId());

        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }

        commande.setClientNom(request.getClientNom());
        commande.setRestaurantId(request.getRestaurantId());
        commande.setAdresseLivraison(request.getAdresseLivraison());

        commande.getLignes().clear();

        double montantTotal = 0.0;

        for (LigneCommandeRequest ligneReq : request.getLignes()) {

            PlatDTO plat =
                    restaurantClient.getPlatById(ligneReq.getPlatId());

            if (plat == null || !plat.getDisponible()) {
                throw new RuntimeException(
                        "Plat not available : " + ligneReq.getPlatId());
            }

            LigneCommande ligne = new LigneCommande();
            ligne.setPlatId(plat.getId());
            ligne.setPlatNom(plat.getNom());
            ligne.setQuantite(ligneReq.getQuantite());
            ligne.setPrixUnitaire(plat.getPrix());
            ligne.setCommande(commande);

            montantTotal += plat.getPrix() * ligneReq.getQuantite();
            commande.getLignes().add(ligne);
        }

        commande.setMontantTotal(montantTotal);

        return commandeRepository.save(commande);
    }

    /* ==========================
       UPDATE STATUT
       ========================== */

    public Commande updateStatut(Long id, String statut) {

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found"));

        commande.setStatut(statut);

        if ("LIVREE".equals(statut) && commande.getLivreurId() != null) {
            livreurRepository.findById(commande.getLivreurId())
                    .ifPresent(livreur -> {
                        livreur.setStatut("DISPONIBLE");
                        livreurRepository.save(livreur);
                    });
        }

        return commandeRepository.save(commande);
    }

    /* ==========================
       DELETE
       ========================== */

    public void deleteCommande(Long id) {

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande not found"));

        if (commande.getLivreurId() != null) {
            livreurRepository.findById(commande.getLivreurId())
                    .ifPresent(livreur -> {
                        livreur.setStatut("DISPONIBLE");
                        livreurRepository.save(livreur);
                    });
        }

        commandeRepository.deleteById(id);
    }
}
