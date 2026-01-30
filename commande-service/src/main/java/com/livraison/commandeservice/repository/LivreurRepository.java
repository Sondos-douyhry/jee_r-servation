package com.livraison.commandeservice.repository;

import com.livraison.commandeservice.entity.Livreur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivreurRepository extends JpaRepository<Livreur, Long> {
    List<Livreur> findByStatut(String statut);
}