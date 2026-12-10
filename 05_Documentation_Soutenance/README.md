# EcoRide API — Service Web RESTful (LSIM3 - SOA et Services Web)

Projet complet de conception et développement d'un service Web RESTful en **Java 17 / Spring Boot 3.3.5**, sécurisé par **Spring Security (HTTP Basic)**, documenté avec **Springdoc OpenAPI / Swagger UI**, accompagné d'une **collection Postman** et d'un **client Python (`requests`)**.

## Structure du projet

```text
ecoride-api/
├── pom.xml
├── src/main/java/com/ecoride/
│   ├── Application.java
│   ├── config/
│   │   ├── OpenApiConfig.java
│   │   └── SecurityConfig.java
│   ├── controller/
│   │   └── VehiculeController.java
│   ├── exception/
│   │   ├── BusinessException.java
│   │   ├── GlobalExceptionHandler.java
│   │   └── ResourceNotFoundException.java
│   ├── model/
│   │   ├── ErrorResponse.java
│   │   ├── StatutVehicule.java
│   │   ├── TypeEnergie.java
│   │   └── Vehicule.java
│   └── service/
│       └── VehiculeService.java
├── src/main/resources/application.properties
├── client-python/
│   ├── client_ecoride.py
│   └── requirements.txt
├── postman/
│   └── EcoRide_API.postman_collection.json
└── docs/
    ├── PRESENTATION_PROJET.md
    └── SCENARIOS_TESTS_POSTMAN.md
```

## Démarrage rapide

### 1. Lancer le serveur Spring Boot (Java 17+)
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
mvn spring-boot:run
```
Le serveur démarre sur `http://localhost:8080`.

### 2. Accéder à Swagger UI et OpenAPI (sans authentification)
- Swagger UI : `http://localhost:8080/swagger-ui/index.html`
- Spécification OpenAPI JSON : `http://localhost:8080/v3/api-docs`

### 3. Identifiants HTTP Basic Authentication
- **Utilisateur admin :** `ecoride` / `ecoride2026`
- **Utilisateur opérateur :** `operateur` / `op1234`

### 4. Exécuter le client Python
```powershell
cd client-python
pip install -r requirements.txt
python client_ecoride.py
```

### 5. Importer la collection Postman
Importer `postman/EcoRide_API.postman_collection.json` dans Postman et exécuter les 17 requêtes (via *Collection Runner* ou manuellement).
