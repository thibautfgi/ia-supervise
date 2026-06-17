package com.timetravel.aimoteur.dto;

import com.timetravel.aimoteur.model.Destination;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * DTOs du quiz de recommandation (exercice 3.2).
 * Le front envoie les reponses au quiz, le moteur calcule la destination ideale
 * et renvoie une explication personnalisee.
 */
public final class RecommendationDtos {

    private RecommendationDtos() {
    }

    /**
     * Reponses du quiz. Chaque valeur est un profil : "culture", "nature" ou "elegance".
     */
    public record QuizRequest(
            @NotNull List<String> answers
    ) {
    }

    public record RecommendationResponse(
            Destination destination,
            String explanation,
            int score
    ) {
    }
}
