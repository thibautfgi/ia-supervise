package com.timetravel.aimoteur.service;

import com.timetravel.aimoteur.dto.RecommendationDtos.RecommendationResponse;
import com.timetravel.aimoteur.model.Destination;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Algorithme de recommandation du quiz (exercice 3.2).
 *
 * Chaque reponse du quiz est un profil ("culture", "nature", "elegance").
 * On compte les profils dominants et on mappe vers la destination la plus adaptee :
 *   - culture  -> Florence 1504 (art, Renaissance, musees)
 *   - nature   -> Cretace (faune, nature sauvage)
 *   - elegance -> Paris 1889 (raffinement, Belle Epoque)
 */
@Service
public class RecommendationService {

    private static final Map<String, String> PROFILE_TO_DESTINATION = Map.of(
            "culture", "florence-1504",
            "nature", "cretace",
            "elegance", "paris-1889"
    );

    private final DestinationCatalog catalog;

    public RecommendationService(DestinationCatalog catalog) {
        this.catalog = catalog;
    }

    public RecommendationResponse recommend(List<String> answers) {
        Map<String, Integer> scores = new LinkedHashMap<>();
        scores.put("culture", 0);
        scores.put("nature", 0);
        scores.put("elegance", 0);

        for (String answer : answers) {
            if (answer != null && scores.containsKey(answer.toLowerCase())) {
                scores.merge(answer.toLowerCase(), 1, Integer::sum);
            }
        }

        String topProfile = scores.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("elegance");

        int score = scores.getOrDefault(topProfile, 0);
        int total = Math.max(1, answers.size());
        int matchPercent = Math.round((score * 100f) / total);

        String destId = PROFILE_TO_DESTINATION.get(topProfile);
        Destination dest = catalog.findById(destId).orElse(catalog.findAll().get(0));

        return new RecommendationResponse(dest, buildExplanation(topProfile, dest, matchPercent), matchPercent);
    }

    private String buildExplanation(String profile, Destination dest, int matchPercent) {
        String reason = switch (profile) {
            case "culture" -> "Vous etes attire par l'art, l'histoire et la beaute des chefs-d'oeuvre. "
                    + dest.name() + " vous plongera au coeur de la Renaissance, parmi les plus grands maitres.";
            case "nature" -> "L'aventure et la nature sauvage vous appellent. "
                    + dest.name() + " vous offre une immersion unique face aux geants de la prehistoire.";
            default -> "Vous recherchez l'elegance et le raffinement. "
                    + dest.name() + " vous fera vivre l'art de vivre flamboyant de la Belle Epoque.";
        };
        return "Votre destination ideale : " + dest.name() + " (compatibilite " + matchPercent + "%). "
                + reason + " A partir de " + dest.priceEuro() + " euros par personne.";
    }
}
