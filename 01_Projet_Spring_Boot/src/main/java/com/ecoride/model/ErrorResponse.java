package com.ecoride.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

/**
 * Objet JSON structuré retourné lors des erreurs fonctionnelles ou techniques.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Structure standardisée d'une réponse d'erreur")
public class ErrorResponse {

    @Schema(description = "Code d'erreur applicatif", example = "RESSOURCE_INTROUVABLE")
    private String code;

    @Schema(description = "Description détaillée de l'erreur", example = "Aucun véhicule trouvé avec l'identifiant 999")
    private String detail;

    @Schema(description = "Code statut HTTP", example = "404")
    private int status;

    @Schema(description = "Horodatage UTC de l'erreur")
    private String timestamp;

    @Schema(description = "Détail des champs invalides (le cas échéant)")
    private Map<String, String> erreurs;

    public ErrorResponse(String code, String detail, int status) {
        this.code = code;
        this.detail = detail;
        this.status = status;
        this.timestamp = Instant.now().toString();
    }

    public ErrorResponse(String code, String detail, int status, Map<String, String> erreurs) {
        this(code, detail, status);
        this.erreurs = erreurs;
    }

    public String getCode() {
        return code;
    }

    public String getDetail() {
        return detail;
    }

    public int getStatus() {
        return status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }
}
