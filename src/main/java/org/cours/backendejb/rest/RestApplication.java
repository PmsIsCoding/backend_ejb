package org.cours.backendejb.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configuration JAX-RS pour l'API REST
 * Toutes les ressources REST seront accessibles sous /api/*
 * 
 * Note: Pour supporter le multipart/form-data (upload de fichiers),
 * Jersey MultiPartFeature est configuré automatiquement via le pom.xml
 */
@ApplicationPath("/api")
public class RestApplication extends Application {
    // Configuration automatique par Jakarta EE
    // TomEE détecte automatiquement tous les contrôleurs JAX-RS
    // et configure Jersey avec les fonctionnalités nécessaires
}
