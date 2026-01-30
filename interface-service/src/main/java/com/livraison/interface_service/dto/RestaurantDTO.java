package com.livraison.interface_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class RestaurantDTO {
    private Long id;
    private String nom;
    private String adresse;
    private String telephone;
    private String type;
    private List<PlatDTO> plats;
}