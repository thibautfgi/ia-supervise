package com.timetravel.aimoteur.controller;

import com.timetravel.aimoteur.dto.ReservationDtos.ReservationRequest;
import com.timetravel.aimoteur.dto.ReservationDtos.ReservationResponse;
import com.timetravel.aimoteur.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint de reservation avec validation automatisee des champs. */
@RestController
@RequestMapping("/api/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping
    public ReservationResponse reserve(@Valid @RequestBody ReservationRequest request) {
        return reservationService.confirm(request);
    }
}
