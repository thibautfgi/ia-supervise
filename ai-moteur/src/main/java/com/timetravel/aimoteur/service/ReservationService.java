package com.timetravel.aimoteur.service;

import com.timetravel.aimoteur.dto.ReservationDtos.ReservationRequest;
import com.timetravel.aimoteur.dto.ReservationDtos.ReservationResponse;
import com.timetravel.aimoteur.model.Destination;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Traitement des reservations. Backend stateless : la reservation est validee
 * (la validation des champs est faite via jakarta.validation dans le controller),
 * un numero de confirmation et un total sont calcules, mais rien n'est persiste.
 *
 * NOTE PERSISTANCE : pour stocker en PostgreSQL, transformez ReservationRequest
 * en entite @Entity et injectez un JpaRepository ici (cf. notes pom.xml).
 */
@Service
public class ReservationService {

    private final DestinationCatalog catalog;

    public ReservationService(DestinationCatalog catalog) {
        this.catalog = catalog;
    }

    public ReservationResponse confirm(ReservationRequest request) {
        Destination dest = catalog.findById(request.destinationId())
                .orElseThrow(() -> new NoSuchElementException(
                        "Destination inconnue : " + request.destinationId()));

        int total = dest.priceEuro() * request.travelers();
        String confirmation = "TT-" + String.format(Locale.ROOT, "%06d",
                ThreadLocalRandom.current().nextInt(0, 1_000_000));

        String message = "Reservation confirmee pour " + request.travelers()
                + " voyageur(s) vers " + dest.name() + ". Un agent temporel vous contactera "
                + "sous 24h pour finaliser le briefing de securite.";

        return new ReservationResponse(
                confirmation,
                dest.name(),
                request.departureDate(),
                request.travelers(),
                total,
                message
        );
    }
}
