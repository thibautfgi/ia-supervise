package com.timetravel.aimoteur;

import com.timetravel.aimoteur.dto.RecommendationDtos.RecommendationResponse;
import com.timetravel.aimoteur.service.DestinationCatalog;
import com.timetravel.aimoteur.service.RecommendationService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests unitaires de l'algorithme de recommandation (sans contexte Spring,
 * donc rapides et sans dependance reseau).
 */
class RecommendationServiceTest {

    private final RecommendationService service =
            new RecommendationService(new DestinationCatalog());

    @Test
    void profilCulturel_recommandeFlorence() {
        RecommendationResponse res = service.recommend(
                List.of("culture", "culture", "culture", "elegance"));
        assertEquals("florence-1504", res.destination().id());
        assertNotNull(res.explanation());
    }

    @Test
    void profilNature_recommandeCretace() {
        RecommendationResponse res = service.recommend(
                List.of("nature", "nature", "nature", "culture"));
        assertEquals("cretace", res.destination().id());
    }

    @Test
    void profilElegance_recommandeParis() {
        RecommendationResponse res = service.recommend(
                List.of("elegance", "elegance", "nature", "elegance"));
        assertEquals("paris-1889", res.destination().id());
        assertEquals(75, res.score());
    }
}
