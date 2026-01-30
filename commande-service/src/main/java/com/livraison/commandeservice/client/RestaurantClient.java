package com.livraison.commandeservice.client;

import com.livraison.commandeservice.dto.PlatDTO;
import com.livraison.commandeservice.dto.RestaurantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurant-service")
public interface RestaurantClient {

    @GetMapping("/restaurants/{id}")
    RestaurantDTO getRestaurantById(@PathVariable Long id);

    @GetMapping("/plats/{id}")
    PlatDTO getPlatById(@PathVariable Long id);
}