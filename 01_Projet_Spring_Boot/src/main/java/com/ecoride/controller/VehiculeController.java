package com.ecoride.controller;

import com.ecoride.model.ErrorResponse;
import com.ecoride.model.StatutVehicule;
import com.ecoride.model.TypeEnergie;
import com.ecoride.model.Vehicule;
import com.ecoride.service.VehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * Contrôleur REST exposant les opérations CRUD sur les véhicules de la flotte EcoRide.
 */
@RestController
@RequestMapping(value = "/api/vehicules", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Véhicules", description = "Opérations de gestion de la flotte de véhicules en autopartage")
public class VehiculeController {

    private final VehiculeService vehiculeService;

    public VehiculeController(VehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @GetMapping
    @Operation(summary = "Lister les véhicules", description = "Retourne la liste complète des véhicules, avec filtrage optionnel par statut et type d'énergie.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des véhicules récupérée avec succès"),
            @ApiResponse(responseCode = "401", description = "Authentification requise", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<Vehicule>> listerVehicules(
            @Parameter(description = "Filtrer par statut") @RequestParam(required = false) StatutVehicule statut,
            @Parameter(description = "Filtrer par type d'énergie") @RequestParam(required = false) TypeEnergie typeEnergie) {
        return ResponseEntity.ok(vehiculeService.listerTous(statut, typeEnergie));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule", description = "Retourne les détails d'un véhicule à partir de son identifiant unique.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "401", description = "Authentification requise", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Vehicule> consulterVehicule(
            @Parameter(description = "Identifiant du véhicule", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.consulterParId(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Ajouter un véhicule", description = "Crée un nouveau véhicule dans la flotte et génère son identifiant côté serveur.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou règle métier non respectée", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentification requise", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Vehicule> creerVehicule(@Valid @RequestBody Vehicule vehicule) {
        Vehicule cree = vehiculeService.creer(vehicule);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cree.getId())
                .toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Modifier un véhicule", description = "Met à jour l'ensemble des informations d'un véhicule existant.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule mis à jour avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentification requise", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Vehicule> modifierVehicule(
            @Parameter(description = "Identifiant du véhicule", example = "1") @PathVariable Long id,
            @Valid @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.modifier(id, vehicule));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule", description = "Supprime définitivement un véhicule de la flotte.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé sans contenu"),
            @ApiResponse(responseCode = "401", description = "Authentification requise", content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable", content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> supprimerVehicule(
            @Parameter(description = "Identifiant du véhicule", example = "1") @PathVariable Long id) {
        vehiculeService.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
