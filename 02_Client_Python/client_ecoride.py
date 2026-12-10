"""
Client Python d'interopérabilité pour le service Web RESTful EcoRide (Spring Boot).
Démontre la consommation d'une API Java sécurisée par HTTP Basic Authentication
depuis une application Python avec la bibliothèque requests.
"""

import json
import sys
from typing import Any, Optional

import requests
from requests.auth import HTTPBasicAuth

BASE_URL = "http://localhost:8080/api/vehicules"
AUTH_VALIDE = HTTPBasicAuth("ecoride", "ecoride2026")
AUTH_INVALIDE = HTTPBasicAuth("ecoride", "mauvais_mot_de_passe")


def afficher_reponse(titre: str, response: requests.Response) -> None:
    """Affiche le code HTTP et le corps JSON formaté d'une réponse."""
    print(f"\n{'=' * 65}")
    print(f"[{titre}]")
    print(f"Méthode & URL : {response.request.method} {response.url}")
    print(f"Code HTTP     : {response.status_code} {response.reason}")
    if response.text:
        try:
            data = response.json()
            print("Réponse JSON  :")
            print(json.dumps(data, indent=2, ensure_ascii=False))
        except ValueError:
            print(f"Réponse brute : {response.text}")
    else:
        print("Réponse       : (Aucun contenu - 204 No Content)")


def lister_vehicules(auth: HTTPBasicAuth = AUTH_VALIDE) -> list[dict[str, Any]]:
    """GET /api/vehicules - Récupère la liste des véhicules."""
    response = requests.get(BASE_URL, auth=auth, headers={"Accept": "application/json"}, timeout=5)
    afficher_reponse("LISTER LES VÉHICULES (GET)", response)
    response.raise_for_status()
    return response.json()


def consulter_vehicule(vehicule_id: int, auth: HTTPBasicAuth = AUTH_VALIDE) -> Optional[dict[str, Any]]:
    """GET /api/vehicules/{id} - Consulte un véhicule par son identifiant."""
    response = requests.get(f"{BASE_URL}/{vehicule_id}", auth=auth, headers={"Accept": "application/json"}, timeout=5)
    afficher_reponse(f"CONSULTER LE VÉHICULE #{vehicule_id} (GET)", response)
    if response.status_code == 200:
        return response.json()
    return None


def creer_vehicule(donnees: dict[str, Any], auth: HTTPBasicAuth = AUTH_VALIDE) -> Optional[dict[str, Any]]:
    """POST /api/vehicules - Crée un nouveau véhicule et retourne la ressource créée."""
    response = requests.post(
        BASE_URL,
        json=donnees,
        auth=auth,
        headers={"Accept": "application/json", "Content-Type": "application/json"},
        timeout=5,
    )
    afficher_reponse("CRÉER UN VÉHICULE (POST)", response)
    if response.status_code == 201:
        return response.json()
    return None


def modifier_vehicule(vehicule_id: int, donnees: dict[str, Any], auth: HTTPBasicAuth = AUTH_VALIDE) -> Optional[dict[str, Any]]:
    """PUT /api/vehicules/{id} - Met à jour un véhicule existant."""
    response = requests.put(
        f"{BASE_URL}/{vehicule_id}",
        json=donnees,
        auth=auth,
        headers={"Accept": "application/json", "Content-Type": "application/json"},
        timeout=5,
    )
    afficher_reponse(f"MODIFIER LE VÉHICULE #{vehicule_id} (PUT)", response)
    if response.status_code == 200:
        return response.json()
    return None


def supprimer_vehicule(vehicule_id: int, auth: HTTPBasicAuth = AUTH_VALIDE) -> bool:
    """DELETE /api/vehicules/{id} - Supprime un véhicule."""
    response = requests.delete(f"{BASE_URL}/{vehicule_id}", auth=auth, timeout=5)
    afficher_reponse(f"SUPPRIMER LE VÉHICULE #{vehicule_id} (DELETE)", response)
    return response.status_code == 204


def tester_cas_erreurs() -> None:
    """Démontre la gestion des erreurs HTTP (401, 404, 400)."""
    # 1. Erreur 401 Unauthorized (mauvais identifiants)
    resp_401 = requests.get(BASE_URL, auth=AUTH_INVALIDE, timeout=5)
    afficher_reponse("TEST ERREUR 401 - IDENTIFIANTS INCORRECTS", resp_401)

    # 2. Erreur 404 Not Found (identifiant inexistant)
    consulter_vehicule(9999)

    # 3. Erreur 400 Bad Request (données invalides : batterie > 100 et tarif négatif)
    vehicule_invalide = {
        "immatriculation": "bad",
        "marque": "T",
        "modele": "",
        "typeEnergie": "ELECTRIQUE",
        "niveauBatterie": 150,
        "tarifHoraire": -5.0,
        "statut": "DISPONIBLE",
        "stationActuelle": "Station Test",
    }
    creer_vehicule(vehicule_invalide)


def main() -> None:
    try:
        # 1. Lister les véhicules initiaux
        flotte_initiale = lister_vehicules()
        print(f"-> Nombre initial de véhicules : {len(flotte_initiale)}")

        # 2. Créer un nouveau véhicule
        nouveau = {
            "immatriculation": "245-TN-7788",
            "marque": "Hyundai",
            "modele": "Kona Electric",
            "typeEnergie": "ELECTRIQUE",
            "niveauBatterie": 95,
            "tarifHoraire": 21.5,
            "statut": "DISPONIBLE",
            "stationActuelle": "Station Ariana - TechnoPole",
        }
        cree = creer_vehicule(nouveau)
        if not cree:
            print("Échec de la création du véhicule.")
            sys.exit(1)

        vehicule_id = cree["id"]
        print(f"-> Véhicule créé avec l'ID attribué par le serveur : {vehicule_id}")

        # 3. Consulter le véhicule créé
        consulter_vehicule(vehicule_id)

        # 4. Modifier le véhicule créé
        modifie = {
            "immatriculation": "245-TN-7788",
            "marque": "Hyundai",
            "modele": "Kona Electric",
            "typeEnergie": "ELECTRIQUE",
            "niveauBatterie": 60,
            "tarifHoraire": 20.0,
            "statut": "EN_LOCATION",
            "stationActuelle": "Station Carthage - Salammbo",
        }
        modifier_vehicule(vehicule_id, modifie)

        # 5. Supprimer le véhicule créé
        if supprimer_vehicule(vehicule_id):
            print(f"-> Véhicule #{vehicule_id} supprimé avec succès.")

        # 6. Tester les cas d'erreur (401, 404, 400)
        tester_cas_erreurs()

    except requests.exceptions.ConnectionError:
        print("\n[ERREUR] Impossible de se connecter à http://localhost:8080.")
        print("Assurez-vous que le serveur Spring Boot EcoRide est démarré.")
        sys.exit(1)


if __name__ == "__main__":
    main()
