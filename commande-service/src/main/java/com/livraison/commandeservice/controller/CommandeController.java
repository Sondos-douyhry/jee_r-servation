package com.livraison.commandeservice.controller;

import com.livraison.commandeservice.dto.CommandeRequest;
import com.livraison.commandeservice.entity.Commande;
import com.livraison.commandeservice.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/commandes")
@CrossOrigin(origins = "*")
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    @PostMapping
    public ResponseEntity<Commande> createCommande(@RequestBody CommandeRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(commandeService.createCommande(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Commande>> getAllCommandes() {
        return ResponseEntity.ok(commandeService.getAllCommandes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Commande> getCommandeById(@PathVariable Long id) {
        return commandeService.getCommandeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/recentes")
    public ResponseEntity<List<Commande>> getCommandesRecentes() {
        return ResponseEntity.ok(commandeService.getCommandesRecentes());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Commande> updateCommande(@PathVariable Long id, @RequestBody CommandeRequest request) {
        try {
            Commande updated = commandeService.updateCommande(id, request);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/statut")  // ← Changé de @PatchMapping en @PutMapping
    public ResponseEntity<Commande> updateStatut(@PathVariable Long id, @RequestParam String statut) {
        try {
            return ResponseEntity.ok(commandeService.updateStatut(id, statut));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommande(@PathVariable Long id) {
        if (commandeService.getCommandeById(id).isPresent()) {
            commandeService.deleteCommande(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}