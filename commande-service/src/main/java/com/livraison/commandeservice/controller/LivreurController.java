package com.livraison.commandeservice.controller;

import com.livraison.commandeservice.entity.Livreur;
import com.livraison.commandeservice.service.LivreurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/livreurs")
@CrossOrigin(origins = "*")
public class LivreurController {

    @Autowired
    private LivreurService livreurService;

    @GetMapping
    public ResponseEntity<List<Livreur>> getAllLivreurs() {
        return ResponseEntity.ok(livreurService.getAllLivreurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livreur> getLivreurById(@PathVariable Long id) {
        return livreurService.getLivreurById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Livreur>> getLivreursDisponibles() {
        return ResponseEntity.ok(livreurService.getLivreursDisponibles());
    }

    @PostMapping
    public ResponseEntity<Livreur> createLivreur(@RequestBody Livreur livreur) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(livreurService.createLivreur(livreur));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livreur> updateLivreur(@PathVariable Long id, @RequestBody Livreur livreur) {
        try {
            livreur.setId(id);
            return ResponseEntity.ok(livreurService.updateLivreur(id, livreur));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/statut")
    public ResponseEntity<Livreur> updateStatut(@PathVariable Long id, @RequestParam String statut) {
        try {
            return ResponseEntity.ok(livreurService.updateStatut(id, statut));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivreur(@PathVariable Long id) {
        if (livreurService.getLivreurById(id).isPresent()) {
            livreurService.deleteLivreur(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}