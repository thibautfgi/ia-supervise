package com.timetravel.aimoteur.controller;

import com.timetravel.aimoteur.model.Destination;
import com.timetravel.aimoteur.service.DestinationCatalog;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Expose le catalogue des destinations au front Angular. */
@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationCatalog catalog;

    public DestinationController(DestinationCatalog catalog) {
        this.catalog = catalog;
    }

    @GetMapping
    public List<Destination> all() {
        return catalog.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Destination> byId(@PathVariable String id) {
        return catalog.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
