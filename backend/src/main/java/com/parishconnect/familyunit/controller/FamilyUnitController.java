
package com.parishconnect.familyunit.controller;

import com.parishconnect.familyunit.dto.CreateFamilyUnitRequest;
import com.parishconnect.familyunit.dto.FamilyUnitResponse;
import com.parishconnect.familyunit.service.FamilyUnitService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/family-units")
public class FamilyUnitController {

    private final FamilyUnitService familyUnitService;

    public FamilyUnitController(FamilyUnitService familyUnitService) {
        this.familyUnitService = familyUnitService;
    }

    // Create a new Family Unit.
    @PostMapping
    public ResponseEntity<FamilyUnitResponse> createFamilyUnit(
            @Valid @RequestBody CreateFamilyUnitRequest request) {

        FamilyUnitResponse response =
                familyUnitService.createFamilyUnit(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Retrieve all Family Units.
    @GetMapping
    public ResponseEntity<List<FamilyUnitResponse>> getAllFamilyUnits() {

        List<FamilyUnitResponse> response =
                familyUnitService.getAllFamilyUnits();

        return ResponseEntity.ok(response);
    }

    // Retrieve Family Units belonging to a particular Parish.
    @GetMapping("/parish/{parishId}")
    public ResponseEntity<List<FamilyUnitResponse>> getFamilyUnitsByParish(
            @PathVariable Long parishId) {

        List<FamilyUnitResponse> response =
                familyUnitService.getFamilyUnitsByParish(parishId);

        return ResponseEntity.ok(response);
    }

    // Retrieve a Family Unit by ID.
    @GetMapping("/{id}")
    public ResponseEntity<FamilyUnitResponse> getFamilyUnitById(
            @PathVariable Long id) {

        FamilyUnitResponse response =
                familyUnitService.getFamilyUnitById(id);

        return ResponseEntity.ok(response);
    }

    // Update a Family Unit.
    @PutMapping("/{id}")
    public ResponseEntity<FamilyUnitResponse> updateFamilyUnit(
            @PathVariable Long id,
            @Valid @RequestBody CreateFamilyUnitRequest request) {

        FamilyUnitResponse response =
                familyUnitService.updateFamilyUnit(id, request);

        return ResponseEntity.ok(response);
    }

    // Deactivate a Family Unit.
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<FamilyUnitResponse> deactivateFamilyUnit(
            @PathVariable Long id) {

        FamilyUnitResponse response =
                familyUnitService.deactivateFamilyUnit(id);

        return ResponseEntity.ok(response);
    }

    // Activate a Family Unit.
    @PatchMapping("/{id}/activate")
    public ResponseEntity<FamilyUnitResponse> activateFamilyUnit(
            @PathVariable Long id) {

        FamilyUnitResponse response =
                familyUnitService.activateFamilyUnit(id);

        return ResponseEntity.ok(response);
    }
}
