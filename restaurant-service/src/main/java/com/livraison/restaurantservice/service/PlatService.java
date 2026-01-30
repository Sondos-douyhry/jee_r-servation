package com.livraison.restaurantservice.service;

import com.livraison.restaurantservice.entity.Plat;
import com.livraison.restaurantservice.entity.Restaurant;
import com.livraison.restaurantservice.repository.PlatRepository;
import com.livraison.restaurantservice.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PlatService {

    @Autowired
    private PlatRepository platRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;



    public List<Plat> getAllPlats() {
        return platRepository.findAll();
    }

    public Optional<Plat> getPlatById(Long id) {
        return platRepository.findById(id);
    }

    public List<Plat> getPlatsByRestaurant(Long restaurantId) {
        return platRepository.findByRestaurantId(restaurantId);
    }



    public Plat createPlat(Long restaurantId, Plat plat) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
        plat.setRestaurant(restaurant);
        return platRepository.save(plat);
    }


    public Plat updatePlat(Long id, Plat plat) {
        Plat existing = platRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat not found"));

        existing.setNom(plat.getNom());
        existing.setDescription(plat.getDescription());
        existing.setPrix(plat.getPrix());
        existing.setCategorie(plat.getCategorie());
        existing.setDisponible(plat.getDisponible());

        return platRepository.save(existing);
    }



    public void deletePlat(Long id) {
        Plat plat = platRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plat not found"));
        platRepository.delete(plat);
    }
}