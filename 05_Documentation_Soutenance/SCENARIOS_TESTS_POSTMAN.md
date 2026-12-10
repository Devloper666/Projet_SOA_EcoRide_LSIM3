# Scénarios de Tests Postman — EcoRide API

Collection associée : `postman/EcoRide_API.postman_collection.json`  
Authentification HTTP Basic configurée : utilisateur `ecoride`, mot de passe `ecoride2026`.

---

## Tableau récapitulatif des scénarios (Cahier des charges §6)

| Scénario | Méthode & URL | En-têtes | Corps (Body) | Code HTTP attendu | Interprétation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Sécurité (sans auth)** | `GET /api/vehicules` | `Accept: application/json` | *(aucun)* | `401 Unauthorized` | Spring Security bloque l'accès aux endpoints `/api/**` sans identifiants et retourne un JSON structuré `NON_AUTORISE`. |
| **Sécurité (mauvais MDP)** | `GET /api/vehicules` | `Authorization: Basic ...` (invalide) | *(aucun)* | `401 Unauthorized` | Les identifiants fournis ne correspondent à aucun utilisateur en mémoire. |
| **6. Liste initiale** | `GET /api/vehicules` | `Accept: application/json`, `Authorization: Basic ...` | *(aucun)* | `200 OK` | Retourne le tableau JSON des 4 véhicules préchargés en mémoire. |
| **7. Création** | `POST /api/vehicules` | `Content-Type: application/json`, `Accept: application/json` | JSON véhicule valide (`246-TN-9090`) | `201 Created` | Le serveur valide les données, génère `id` (ex: `5`), ajoute le véhicule et renvoie l'en-tête `Location`. |
| **8. Vérification liste** | `GET /api/vehicules` | `Accept: application/json` | *(aucun)* | `200 OK` | Le véhicule créé avec l'ID généré apparaît bien dans la liste retournée. |
| **9. Consultation par ID** | `GET /api/vehicules/{{vehiculeId}}` | `Accept: application/json` | *(aucun)* | `200 OK` | Retourne uniquement l'objet JSON correspondant à l'identifiant créé. |
| **10. Modification** | `PUT /api/vehicules/{{vehiculeId}}` | `Content-Type: application/json` | JSON mis à jour (`statut: EN_LOCATION`, `niveauBatterie: 55`) | `200 OK` | Le véhicule existant est mis à jour et retourné avec ses nouvelles valeurs. |
| **11. Suppression** | `DELETE /api/vehicules/{{vehiculeId}}` | `Authorization: Basic ...` | *(aucun)* | `204 No Content` | Le véhicule est supprimé sans corps de réponse. Un `GET` suivant sur cet ID retourne `404 Not Found`. |
| **12a. Corps vide** | `POST /api/vehicules` | `Content-Type: application/json` | *(vide)* | `400 Bad Request` | `HttpMessageNotReadableException` interceptée : retourne code `REQUETE_MAL_FORMEE`. |
| **12b. JSON mal formé** | `POST /api/vehicules` | `Content-Type: application/json` | `{ "immatriculation": "246-TN-9091", "marque": ` | `400 Bad Request` | Erreur de syntaxe JSON interceptée par `GlobalExceptionHandler` (`REQUETE_MAL_FORMEE`). |
| **13. Données invalides** | `POST /api/vehicules` | `Content-Type: application/json` | `niveauBatterie: 140`, `tarifHoraire: -2.0`, `marque: ""` | `400 Bad Request` | Bean Validation rejette la requête (`DONNEES_INVALIDES`) et détaille chaque champ erroné dans `erreurs`. |
| **14a. PUT ID inexistant** | `PUT /api/vehicules/9999` | `Content-Type: application/json` | JSON véhicule valide | `404 Not Found` | `ResourceNotFoundException` interceptée : retourne `RESSOURCE_INTROUVABLE`. |
| **14b. DELETE ID inexistant** | `DELETE /api/vehicules/9999` | `Authorization: Basic ...` | *(aucun)* | `404 Not Found` | La ressource cible n'existe pas en mémoire (`RESSOURCE_INTROUVABLE`). |
| **15a. Accept JSON** | `GET /api/vehicules` | `Accept: application/json` | *(aucun)* | `200 OK` | Le contrôleur produit `application/json`, la négociation de contenu réussit. |
| **15b. Accept XML** | `GET /api/vehicules` | `Accept: text/xml` | *(aucun)* | `406 Not Acceptable` | Le contrôleur est configuré avec `produces = MediaType.APPLICATION_JSON_VALUE` et aucun convertisseur XML n'est activé ; Spring rejette la demande de format XML avec `406 Not Acceptable`. |
