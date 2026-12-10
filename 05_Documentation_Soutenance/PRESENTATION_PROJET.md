# Présentation du Projet — EcoRide API

**Module :** SOA et Services Web (LSIM3)  
**Enseignante :** Mme Imen Nbiba  

---

## 1. Titre du projet et domaine métier choisi
- **Titre :** EcoRide API — Service Web RESTful de gestion d'une flotte de véhicules en autopartage
- **Domaine métier :** Mobilité urbaine durable / Autopartage (Car-sharing)

## 2. Problématique et besoin
Les opérateurs d'autopartage urbain doivent suivre en temps réel l'état de leur flotte répartie sur plusieurs stations : disponibilité des véhicules, niveau de charge des batteries, tarification horaire et mise en maintenance.  
L'absence d'une interface standardisée empêche l'application mobile des usagers, le portail de supervision des techniciens et les systèmes partenaires (bornes de recharge, facturation) de consulter et de mettre à jour la flotte de façon fiable et sécurisée.

**EcoRide API** répond à ce besoin en exposant un service Web RESTful JSON, documenté via OpenAPI/Swagger UI et protégé par authentification HTTP Basic.

## 3. Utilisateurs et systèmes consommateurs
- **Application mobile des usagers :** consulte les véhicules disponibles (`GET /api/vehicules?statut=DISPONIBLE`) et leur niveau de batterie.
- **Portail d'administration / Exploitation :** ajoute de nouveaux véhicules (`POST`), met à jour leur station ou leur statut (`PUT`), ou retire un véhicule du parc (`DELETE`).
- **Scripts de supervision / Clients tiers (ex: Client Python) :** automatisent les contrôles de flotte et la remontée d'état via des appels HTTP REST.

## 4. Ressource métier principale : `Vehicule`

| Attribut | Type | Contraintes & Règles métier |
| :--- | :--- | :--- |
| `id` | `Long` | Identifiant unique généré automatiquement côté serveur |
| `immatriculation` | `String` | Obligatoire, unique dans la flotte, format `^[A-Z0-9-]{4,15}$` (ex: `234-TN-1024`) |
| `marque` | `String` | Obligatoire, 2 à 50 caractères |
| `modele` | `String` | Obligatoire, 1 à 50 caractères |
| `typeEnergie` | `Enum` | Obligatoire : `ELECTRIQUE`, `HYBRIDE`, `ESSENCE` |
| `niveauBatterie` | `Integer` | Obligatoire, compris entre `0` et `100` (%). Si `< 15%`, le statut ne peut pas être `DISPONIBLE` |
| `tarifHoraire` | `Double` | Obligatoire, supérieur ou égal à `0.5` DT |
| `statut` | `Enum` | Obligatoire : `DISPONIBLE`, `EN_LOCATION`, `EN_MAINTENANCE` |
| `stationActuelle` | `String` | Obligatoire, 2 à 100 caractères |

## 5. Liste des opérations et endpoints REST

| Opération | Méthode HTTP | Endpoint | Codes HTTP |
| :--- | :--- | :--- | :--- |
| Lister les véhicules (avec filtres optionnels `statut`, `typeEnergie`) | `GET` | `/api/vehicules` | `200 OK`, `401 Unauthorized` |
| Consulter un véhicule par ID | `GET` | `/api/vehicules/{id}` | `200 OK`, `401`, `404 Not Found` |
| Créer un véhicule | `POST` | `/api/vehicules` | `201 Created`, `400 Bad Request`, `401` |
| Modifier un véhicule existant | `PUT` | `/api/vehicules/{id}` | `200 OK`, `400`, `401`, `404 Not Found` |
| Supprimer un véhicule | `DELETE` | `/api/vehicules/{id}` | `204 No Content`, `401`, `404 Not Found` |
| Documentation OpenAPI (JSON) | `GET` | `/v3/api-docs` | `200 OK` (Accès public) |
| Interface Swagger UI | `GET` | `/swagger-ui/index.html` | `200 OK` (Accès public) |
