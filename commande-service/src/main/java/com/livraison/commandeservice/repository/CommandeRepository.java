package com.livraison.commandeservice.repository;

import com.livraison.commandeservice.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByStatut(String statut);
    List<Commande> findByRestaurantId(Long restaurantId);
    List<Commande> findByDateCommandeAfter(LocalDateTime date);
}