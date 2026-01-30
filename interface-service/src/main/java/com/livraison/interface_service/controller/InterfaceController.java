package com.livraison.interface_service.controller;

import com.livraison.interface_service.client.RestaurantClient;
import com.livraison.interface_service.client.CommandeClient;
import com.livraison.interface_service.dto.CommandeRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class InterfaceController {

    @Autowired
    private RestaurantClient restaurantClient;

    @Autowired
    private CommandeClient commandeClient;

    @GetMapping("/restaurants")
    public ResponseEntity<?> getAllRestaurants() {
        try {
            return ResponseEntity.ok(restaurantClient.getAllRestaurants());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/restaurants/{id}")
    public ResponseEntity<?> getRestaurantById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(restaurantClient.getRestaurantById(id));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/restaurants")
    public ResponseEntity<?> createRestaurant(@RequestBody Object restaurant) {
        try {
            return ResponseEntity.ok(restaurantClient.createRestaurant(restaurant));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PutMapping("/restaurants/{id}")
    public ResponseEntity<?> updateRestaurant(@PathVariable Long id, @RequestBody Object restaurant) {
        try {
            return ResponseEntity.ok(restaurantClient.updateRestaurant(id, restaurant));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @DeleteMapping("/restaurants/{id}")
    public ResponseEntity<?> deleteRestaurant(@PathVariable Long id) {
        try {
            restaurantClient.deleteRestaurant(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/plats")
    public ResponseEntity<?> getAllPlats() {
        try {
            return ResponseEntity.ok(restaurantClient.getAllPlats());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/plats/restaurant/{restaurantId}")
    public ResponseEntity<?> createPlat(@PathVariable Long restaurantId, @RequestBody Object plat) {
        try {
            return ResponseEntity.ok(restaurantClient.createPlat(restaurantId, plat));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PutMapping("/plats/{id}")
    public ResponseEntity<?> updatePlat(@PathVariable Long id, @RequestBody Object plat) {
        try {
            return ResponseEntity.ok(restaurantClient.updatePlat(id, plat));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @DeleteMapping("/plats/{id}")
    public ResponseEntity<?> deletePlat(@PathVariable Long id) {
        try {
            restaurantClient.deletePlat(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/commandes")
    public ResponseEntity<?> getAllCommandes() {
        try {
            return ResponseEntity.ok(commandeClient.getAllCommandes());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/commandes")
    public ResponseEntity<?> createCommande(@RequestBody CommandeRequest request) {
        try {
            return ResponseEntity.ok(commandeClient.createCommande(request));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/commandes/recentes")
    public ResponseEntity<?> getRecentCommandes() {
        try {
            return ResponseEntity.ok(commandeClient.getRecentCommandes());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PutMapping("/commandes/{id}/statut")
    public ResponseEntity<?> updateCommandeStatut(@PathVariable Long id, @RequestParam String statut) {
        try {
            return ResponseEntity.ok(commandeClient.updateStatut(id, statut));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/livreurs")
    public ResponseEntity<?> getAllLivreurs() {
        try {
            return ResponseEntity.ok(commandeClient.getAllLivreurs());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/livreurs")
    public ResponseEntity<?> createLivreur(@RequestBody Object livreur) {
        try {
            return ResponseEntity.ok(commandeClient.createLivreur(livreur));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @PutMapping("/livreurs/{id}")
    public ResponseEntity<?> updateLivreur(@PathVariable Long id, @RequestBody Object livreur) {
        try {
            return ResponseEntity.ok(commandeClient.updateLivreur(id, livreur));
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @DeleteMapping("/livreurs/{id}")
    public ResponseEntity<?> deleteLivreur(@PathVariable Long id) {
        try {
            commandeClient.deleteLivreur(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur: " + e.getMessage());
        }
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        return ResponseEntity.ok("API fonctionne correctement!");
    }
}