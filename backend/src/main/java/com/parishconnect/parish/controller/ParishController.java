
package com.parishconnect.parish.controller;

import com.parishconnect.parish.dto.CreateParishRequest;
import com.parishconnect.parish.dto.ParishResponse;
import com.parishconnect.parish.service.ParishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parishes")
public class ParishController {

    private final ParishService parishService;

    // Constructor injection
    public ParishController(ParishService parishService) {
        this.parishService = parishService;
    }

    // Create a new Parish
    @PostMapping
    public ResponseEntity<ParishResponse> createParish(
            @Valid @RequestBody CreateParishRequest request) {

        ParishResponse createdParish =
                parishService.createParish(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdParish);
    }

    // Get all Parishes
    @GetMapping
    public ResponseEntity<List<ParishResponse>> getAllParishes() {

        List<ParishResponse> parishes =
                parishService.getAllParishes();

        return ResponseEntity.ok(parishes);
    }

    // Get a Parish by ID
    @GetMapping("/{id}")
    public ResponseEntity<ParishResponse> getParishById(
            @PathVariable Long id) {

        ParishResponse parish =
                parishService.getParishById(id);

        return ResponseEntity.ok(parish);
    }

    // Update Parish details
    @PutMapping("/{id}")
    public ResponseEntity<ParishResponse> updateParish(
            @PathVariable Long id,
            @Valid @RequestBody CreateParishRequest request) {

        ParishResponse parish =
                parishService.updateParish(id, request);

        return ResponseEntity.ok(parish);
    }

    // Deactivate a Parish
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ParishResponse> deactivateParish(
            @PathVariable Long id) {

        ParishResponse parish =
                parishService.deactivateParish(id);

        return ResponseEntity.ok(parish);
    }

    // Activate a Parish
    @PatchMapping("/{id}/activate")
    public ResponseEntity<ParishResponse> activateParish(
            @PathVariable Long id) {

        ParishResponse parish =
                parishService.activateParish(id);

        return ResponseEntity.ok(parish);
    }
}
