package com.timetravel.aimoteur.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/**
 * DTOs du formulaire de reservation (exercice 1.1 optionnel).
 * Validation cote serveur via jakarta.validation. Aucune persistance par defaut
 * (backend stateless) : la reservation est validee et un numero de confirmation
 * est genere. Pour persister, voir les notes PostgreSQL du pom.xml.
 */
public final class ReservationDtos {

    private ReservationDtos() {
    }

    public record ReservationRequest(
            @NotBlank(message = "Le nom est obligatoire")
            String fullName,

            @NotBlank(message = "L'email est obligatoire")
            @Email(message = "Email invalide")
            String email,

            @NotBlank(message = "La destination est obligatoire")
            String destinationId,

            @NotNull(message = "La date de depart est obligatoire")
            @Future(message = "La date de depart doit etre dans le futur")
            LocalDate departureDate,

            @Min(value = 1, message = "Au moins 1 voyageur")
            int travelers
    ) {
    }

    public record ReservationResponse(
            String confirmationNumber,
            String destinationName,
            LocalDate departureDate,
            int travelers,
            int totalPriceEuro,
            String message
    ) {
    }
}
