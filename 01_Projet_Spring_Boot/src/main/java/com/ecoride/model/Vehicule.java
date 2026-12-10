package com.ecoride.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Représente un véhicule de la flotte d'autopartage EcoRide.
 */
@Schema(description = "Représentation d'un véhicule en autopartage")
public class Vehicule {

    @Schema(description = "Identifiant unique généré automatiquement par le serveur", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "L'immatriculation est obligatoire")
    @Pattern(regexp = "^[A-Z0-9-]{4,15}$", message = "L'immatriculation doit contenir entre 4 et 15 caractères alphanumériques majuscules ou tirets (ex: 234-TN-4512)")
    @Schema(description = "Numéro d'immatriculation unique du véhicule", example = "234-TN-4512")
    private String immatriculation;

    @NotBlank(message = "La marque est obligatoire")
    @Size(min = 2, max = 50, message = "La marque doit contenir entre 2 et 50 caractères")
    @Schema(description = "Constructeur du véhicule", example = "Renault")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    @Size(min = 1, max = 50, message = "Le modèle doit contenir entre 1 et 50 caractères")
    @Schema(description = "Modèle commercial du véhicule", example = "Megane E-Tech")
    private String modele;

    @NotNull(message = "Le type d'énergie est obligatoire (ELECTRIQUE, HYBRIDE, ESSENCE)")
    @Schema(description = "Type de motorisation", example = "ELECTRIQUE")
    private TypeEnergie typeEnergie;

    @NotNull(message = "Le niveau de batterie/carburant est obligatoire")
    @Min(value = 0, message = "Le niveau de batterie/carburant doit être au minimum 0%")
    @Max(value = 100, message = "Le niveau de batterie/carburant ne peut pas dépasser 100%")
    @Schema(description = "Niveau de charge ou de carburant en pourcentage (0 à 100)", example = "88")
    private Integer niveauBatterie;

    @NotNull(message = "Le tarif horaire est obligatoire")
    @DecimalMin(value = "0.5", message = "Le tarif horaire doit être supérieur ou égal à 0.50 DT")
    @Schema(description = "Tarif de location par heure en Dinars Tunisiens (DT)", example = "18.5")
    private Double tarifHoraire;

    @NotNull(message = "Le statut est obligatoire (DISPONIBLE, EN_LOCATION, EN_MAINTENANCE)")
    @Schema(description = "Statut actuel du véhicule", example = "DISPONIBLE")
    private StatutVehicule statut;

    @NotBlank(message = "La station actuelle est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom de la station doit contenir entre 2 et 100 caractères")
    @Schema(description = "Station de rattachement actuelle", example = "Station Lac 2 - Tunis")
    private String stationActuelle;

    public Vehicule() {
    }

    public Vehicule(Long id, String immatriculation, String marque, String modele,
                    TypeEnergie typeEnergie, Integer niveauBatterie, Double tarifHoraire,
                    StatutVehicule statut, String stationActuelle) {
        this.id = id;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.typeEnergie = typeEnergie;
        this.niveauBatterie = niveauBatterie;
        this.tarifHoraire = tarifHoraire;
        this.statut = statut;
        this.stationActuelle = stationActuelle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public TypeEnergie getTypeEnergie() {
        return typeEnergie;
    }

    public void setTypeEnergie(TypeEnergie typeEnergie) {
        this.typeEnergie = typeEnergie;
    }

    public Integer getNiveauBatterie() {
        return niveauBatterie;
    }

    public void setNiveauBatterie(Integer niveauBatterie) {
        this.niveauBatterie = niveauBatterie;
    }

    public Double getTarifHoraire() {
        return tarifHoraire;
    }

    public void setTarifHoraire(Double tarifHoraire) {
        this.tarifHoraire = tarifHoraire;
    }

    public StatutVehicule getStatut() {
        return statut;
    }

    public void setStatut(StatutVehicule statut) {
        this.statut = statut;
    }

    public String getStationActuelle() {
        return stationActuelle;
    }

    public void setStationActuelle(String stationActuelle) {
        this.stationActuelle = stationActuelle;
    }
}
