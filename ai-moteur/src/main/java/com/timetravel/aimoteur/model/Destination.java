package com.timetravel.aimoteur.model;

/**
 * Destination temporelle de l'agence.
 *
 * NOTE PERSISTANCE : pour passer en PostgreSQL, ajoutez les annotations
 * JPA (@Entity, @Id ...) ici et activez spring-boot-starter-data-jpa dans le pom.
 * Le backend est volontairement stateless par defaut.
 */
public record Destination(
        String id,
        String name,
        String era,
        String tagline,
        String description,
        int priceEuro,
        int durationDays,
        String image,
        String video,
        String[] highlights
) {
}
