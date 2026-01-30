package com.livraison.commandeservice.service;

import com.livraison.commandeservice.entity.Livreur;
import com.livraison.commandeservice.repository.LivreurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivreurService {

    @Autowired
    private LivreurRepository livreurRepository;

    /* ==========================
       READ
       ========================== */

    public List<Livreur> getAllLivreurs() {
        return livreurRepository.findAll();
    }

    public Optional<Livreur> getLivreurById(Long id) {
        return livreurRepository.findById(id);
    }

    public List<Livreur> getLivreursDisponibles() {
        return livreurRepository.findByStatut("DISPONIBLE");
    }

    /* ==========================
       CREATE
       ========================== */

    public Livreur createLivreur(Livreur livreur) {
        if (livreur.getStatut() == null) {
            livreur.setStatut("DISPONIBLE");
        }
        return livreurRepository.save(livreur);
    }

    /* ==========================
       UPDATE
       ========================== */

    public Livreur updateLivreur(Long id, Livreur livreur) {
        Livreur existing = livreurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livreur not found"));

        existing.setNom(livreur.getNom());
        existing.setTelephone(livreur.getTelephone());
        existing.setPosition(livreur.getPosition());
        existing.setStatut(livreur.getStatut());

        return livreurRepository.save(existing);
    }

    public Livreur updateStatut(Long id, String statut) {
        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livreur not found"));
        livreur.setStatut(statut);
        return livreurRepository.save(livreur);
    }

    /* ==========================
       DELETE
       ========================== */

    public void deleteLivreur(Long id) {
        Livreur livreur = livreurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livreur not found"));

        // Optionnel : empêcher la suppression s'il est occupé
        if ("OCCUPE".equals(livreur.getStatut())) {
            throw new RuntimeException("Impossible de supprimer un livreur occupé");
        }

        livreurRepository.deleteById(id);
    }
}