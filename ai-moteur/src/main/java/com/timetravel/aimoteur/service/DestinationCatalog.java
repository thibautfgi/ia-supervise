package com.timetravel.aimoteur.service;

import com.timetravel.aimoteur.model.Destination;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Catalogue en memoire des 3 destinations temporelles.
 * Source unique de verite, partagee par les controllers, la recommandation
 * et le contexte injecte au chatbot Mistral.
 */
@Service
public class DestinationCatalog {

    private final List<Destination> destinations = List.of(
            new Destination(
                    "paris-1889",
                    "Paris 1889",
                    "Belle Epoque",
                    "L'elegance de l'Exposition Universelle",
                    "Plongez dans le Paris flamboyant de 1889, au coeur de l'Exposition "
                            + "Universelle. Assistez a l'inauguration de la Tour Eiffel, flanez sur "
                            + "les grands boulevards illumines et savourez l'art de vivre de la Belle "
                            + "Epoque, entre cafes litteraires, cabarets et innovations technologiques.",
                    12500,
                    4,
                    "assets/images/paris.jpg",
                    "assets/videos/paris.mp4",
                    new String[]{
                            "Inauguration de la Tour Eiffel",
                            "Exposition Universelle de 1889",
                            "Cabarets et cafes de Montmartre",
                            "Diner gastronomique Belle Epoque"
                    }
            ),
            new Destination(
                    "cretace",
                    "Cretace",
                    "-65 millions d'annees",
                    "Face a face avec les geants de la prehistoire",
                    "Remontez 65 millions d'annees en arriere, a la fin du Cretace. Observez "
                            + "les derniers grands dinosaures dans leur habitat naturel, traversez des "
                            + "forets primaires luxuriantes et vivez une aventure d'exception sous haute "
                            + "securite, encadree par nos guides paleontologues.",
                    24900,
                    5,
                    "assets/images/cretace.jpg",
                    "assets/videos/cretace.mp4",
                    new String[]{
                            "Observation de Tyrannosaures en milieu sauvage",
                            "Safari prehistorique securise",
                            "Forets primaires et faune geante",
                            "Bivouac d'exception sous les etoiles du Cretace"
                    }
            ),
            new Destination(
                    "florence-1504",
                    "Florence 1504",
                    "Renaissance italienne",
                    "Au berceau de l'art et du genie",
                    "Decouvrez Florence en 1504, au sommet de la Renaissance. Rencontrez les "
                            + "maitres qui ont change l'histoire de l'art, assistez a l'installation du "
                            + "David de Michel-Ange et arpentez les ateliers ou naissent les chefs-d'oeuvre, "
                            + "entre mecenat des Medicis et effervescence intellectuelle.",
                    18700,
                    4,
                    "assets/images/florence.jpg",
                    "assets/videos/florence.mp4",
                    new String[]{
                            "Installation du David de Michel-Ange",
                            "Ateliers des maitres de la Renaissance",
                            "Palais et jardins des Medicis",
                            "Banquet florentin et musique d'epoque"
                    }
            )
    );

    public List<Destination> findAll() {
        return destinations;
    }

    public Optional<Destination> findById(String id) {
        return destinations.stream().filter(d -> d.id().equals(id)).findFirst();
    }
}
