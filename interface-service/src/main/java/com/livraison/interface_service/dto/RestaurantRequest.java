package com.livraison.interface_service.dto;

public class RestaurantRequest {
    private String nom;
    private String adresse;
    private String telephone;
    private String typesCuisine;
    private Boolean ouvert;

    public RestaurantRequest() {}

    public RestaurantRequest(String nom, String adresse, String telephone, String typesCuisine, Boolean ouvert) {
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.typesCuisine = typesCuisine;
        this.ouvert = ouvert;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getTypesCuisine() {
        return typesCuisine;
    }

    public void setTypesCuisine(String typesCuisine) {
        this.typesCuisine = typesCuisine;
    }

    public Boolean getOuvert() {
        return ouvert;
    }

    public void setOuvert(Boolean ouvert) {
        this.ouvert = ouvert;
    }
}