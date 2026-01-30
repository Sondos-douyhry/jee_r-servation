package com.livraison.interface_service.client;

import com.livraison.interface_service.dto.CommandeRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "commande-service")
public interface CommandeClient {

    @GetMapping("/commandes")
    List<Object> getAllCommandes();

    @GetMapping("/commandes/{id}")
    Object getCommandeById(@PathVariable Long id);

    @GetMapping("/commandes/recentes")
    List<Object> getRecentCommandes();

    @PostMapping("/commandes")
    Object createCommande(@RequestBody CommandeRequest request);

    @PutMapping("/commandes/{id}/statut")
    Object updateStatut(@PathVariable Long id, @RequestParam String statut);

    @GetMapping("/livreurs")
    List<Object> getAllLivreurs();

    @PostMapping("/livreurs")
    Object createLivreur(@RequestBody Object livreur);

    @PutMapping("/livreurs/{id}")
    Object updateLivreur(@PathVariable Long id, @RequestBody Object livreur);

    @DeleteMapping("/livreurs/{id}")
    void deleteLivreur(@PathVariable Long id);
}