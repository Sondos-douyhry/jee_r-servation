package com.livraison.restaurantservice.controller;

import com.livraison.restaurantservice.entity.Plat;
import com.livraison.restaurantservice.service.PlatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/plats")
@CrossOrigin(origins = "*")
public class PlatController {

    @Autowired
    private PlatService platService;

    @GetMapping
    public ResponseEntity<List<Plat>> getAllPlats() {
        return ResponseEntity.ok(platService.getAllPlats());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plat> getPlatById(@PathVariable Long id) {
        return platService.getPlatById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Plat>> getPlatsByRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(platService.getPlatsByRestaurant(restaurantId));
    }

    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<Plat> createPlat(@PathVariable Long restaurantId, @RequestBody Plat plat) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(platService.createPlat(restaurantId, plat));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Plat> updatePlat(@PathVariable Long id, @RequestBody Plat plat) {
        try {
            return ResponseEntity.ok(platService.updatePlat(id, plat));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlat(@PathVariable Long id) {
        platService.deletePlat(id);
        return ResponseEntity.noContent().build();
    }
}