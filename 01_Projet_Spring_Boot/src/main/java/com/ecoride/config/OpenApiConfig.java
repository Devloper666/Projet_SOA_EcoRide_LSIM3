package com.ecoride.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration OpenAPI / Swagger UI pour l'API EcoRide.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String schemeName = "basicAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("EcoRide API — Gestion de Flotte d'Autopartage")
                        .version("1.0.0")
                        .description("Service Web RESTful développé dans le cadre du module SOA et Services Web (LSIM3). "
                                + "Permet de gérer les véhicules d'une flotte de mobilité urbaine (opérations CRUD, "
                                + "validation métier, sécurité HTTP Basic et documentation OpenAPI).")
                        .contact(new Contact()
                                .name("Équipe EcoRide - LSIM3")
                                .email("contact@ecoride.tn")))
                .addSecurityItem(new SecurityRequirement().addList(schemeName))
                .components(new Components()
                        .addSecuritySchemes(schemeName, new SecurityScheme()
                                .name(schemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic")));
    }
}
