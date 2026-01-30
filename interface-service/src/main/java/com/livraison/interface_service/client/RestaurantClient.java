package com.livraison.interface_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    @GetMapping("/restaurants")
    List<Object> getAllRestaurants();

    @GetMapping("/restaurants/{id}")
    Object getRestaurantById(@PathVariable Long id);

    @PostMapping("/restaurants")
    Object createRestaurant(@RequestBody Object restaurant);

    @PutMapping("/restaurants/{id}")
    Object updateRestaurant(@PathVariable Long id, @RequestBody Object restaurant);

    @DeleteMapping("/restaurants/{id}")
    void deleteRestaurant(@PathVariable Long id);

    @GetMapping("/plats")
    List<Object> getAllPlats();

    @PostMapping("/plats/restaurant/{restaurantId}")
    Object createPlat(@PathVariable Long restaurantId, @RequestBody Object plat);

    @PutMapping("/plats/{id}")
    Object updatePlat(@PathVariable Long id, @RequestBody Object plat);

    @DeleteMapping("/plats/{id}")
    void deletePlat(@PathVariable Long id);
}