package com.ecoride.service;

import com.ecoride.exception.BusinessException;
import com.ecoride.exception.ResourceNotFoundException;
import com.ecoride.model.StatutVehicule;
import com.ecoride.model.TypeEnergie;
import com.ecoride.model.Vehicule;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Couche métier gérant le stockage en mémoire et les règles de gestion de la flotte EcoRide.
 */
@Service
public class VehiculeService {

    private final Map<Long, Vehicule> flotte = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @PostConstruct
    public void initData() {
        creer(new Vehicule(null, "234-TN-1024", "Renault", "Zoe E-Tech",
                TypeEnergie.ELECTRIQUE, 92, 16.0, StatutVehicule.DISPONIBLE, "Station Lac 2 - Tunis"));
        creer(new Vehicule(null, "241-TN-5580", "Peugeot", "e-208",
                TypeEnergie.ELECTRIQUE, 78, 17.5, StatutVehicule.DISPONIBLE, "Station Centre Ville - Tunis"));
        creer(new Vehicule(null, "229-TN-8811", "Toyota", "Yaris Hybrid",
                TypeEnergie.HYBRIDE, 65, 19.0, StatutVehicule.EN_LOCATION, "Station Corniche - Sousse"));
        creer(new Vehicule(null, "218-TN-3309", "Dacia", "Spring Electric",
                TypeEnergie.ELECTRIQUE, 24, 12.0, StatutVehicule.EN_MAINTENANCE, "Station Centre - Sfax"));
    }

    public List<Vehicule> listerTous(StatutVehicule statut, TypeEnergie typeEnergie) {
        return flotte.values().stream()
                .filter(v -> statut == null || v.getStatut() == statut)
                .filter(v -> typeEnergie == null || v.getTypeEnergie() == typeEnergie)
                .sorted(Comparator.comparing(Vehicule::getId))
                .toList();
    }

    public Vehicule consulterParId(Long id) {
        Vehicule vehicule = flotte.get(id);
        if (vehicule == null) {
            throw new ResourceNotFoundException("Aucun véhicule trouvé avec l'identifiant " + id);
        }
        return vehicule;
    }

    public synchronized Vehicule creer(Vehicule nouveau) {
        verifierUniciteImmatriculation(nouveau.getImmatriculation(), null);
        verifierRegleBatterieMaintenance(nouveau);

        long id = idGenerator.incrementAndGet();
        Vehicule cree = new Vehicule(
                id,
                nouveau.getImmatriculation(),
                nouveau.getMarque(),
                nouveau.getModele(),
                nouveau.getTypeEnergie(),
                nouveau.getNiveauBatterie(),
                nouveau.getTarifHoraire(),
                nouveau.getStatut(),
                nouveau.getStationActuelle()
        );
        flotte.put(id, cree);
        return cree;
    }

    public synchronized Vehicule modifier(Long id, Vehicule modifications) {
        Vehicule existant = consulterParId(id);
        verifierUniciteImmatriculation(modifications.getImmatriculation(), id);
        verifierRegleBatterieMaintenance(modifications);

        existant.setImmatriculation(modifications.getImmatriculation());
        existant.setMarque(modifications.getMarque());
        existant.setModele(modifications.getModele());
        existant.setTypeEnergie(modifications.getTypeEnergie());
        existant.setNiveauBatterie(modifications.getNiveauBatterie());
        existant.setTarifHoraire(modifications.getTarifHoraire());
        existant.setStatut(modifications.getStatut());
        existant.setStationActuelle(modifications.getStationActuelle());
        return existant;
    }

    public void supprimer(Long id) {
        Vehicule supprime = flotte.remove(id);
        if (supprime == null) {
            throw new ResourceNotFoundException("Impossible de supprimer : aucun véhicule trouvé avec l'identifiant " + id);
        }
    }

    private void verifierUniciteImmatriculation(String immatriculation, Long idExclu) {
        boolean existe = flotte.values().stream()
                .anyMatch(v -> v.getImmatriculation().equalsIgnoreCase(immatriculation)
                        && (idExclu == null || !v.getId().equals(idExclu)));
        if (existe) {
            throw new BusinessException(
                    "IMMATRICULATION_DEJA_UTILISEE",
                    "Un véhicule avec l'immatriculation '" + immatriculation + "' existe déjà dans la flotte."
            );
        }
    }

    private void verifierRegleBatterieMaintenance(Vehicule v) {
        if (v.getStatut() == StatutVehicule.DISPONIBLE && v.getNiveauBatterie() < 15) {
            throw new BusinessException(
                    "BATTERIE_INSUFFISANTE_POUR_LOCATION",
                    "Un véhicule avec moins de 15% de batterie/carburant ne peut pas être mis au statut DISPONIBLE."
            );
        }
    }
}
