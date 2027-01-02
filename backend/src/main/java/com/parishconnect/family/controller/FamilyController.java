
package com.parishconnect.family.controller;

import com.parishconnect.family.dto.CreateFamilyRequest;
import com.parishconnect.family.dto.FamilyResponse;
import com.parishconnect.family.dto.UpdateFamilyRequest;
import com.parishconnect.family.service.FamilyService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/families")
public class FamilyController {

    private final FamilyService familyService;

    // Constructor injection.
    public FamilyController(FamilyService familyService) {
        this.familyService = familyService;
    }

    // Create a new Family.
    @PostMapping
    public ResponseEntity<FamilyResponse> createFamily(
            @Valid @RequestBody CreateFamilyRequest request) {

        FamilyResponse response = familyService.createFamily(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Retrieve all Families.
    @GetMapping
    public ResponseEntity<List<FamilyResponse>> getAllFamilies() {

        return ResponseEntity.ok(
                familyService.getAllFamilies()
        );
    }

    // Retrieve a Family by ID.
    @GetMapping("/{id}")
    public ResponseEntity<FamilyResponse> getFamilyById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                familyService.getFamilyById(id)
        );
    }

    // Retrieve Families belonging to a Family Unit.
    @GetMapping("/family-unit/{familyUnitId}")
    public ResponseEntity<List<FamilyResponse>> getFamiliesByFamilyUnit(
            @PathVariable Long familyUnitId) {

        return ResponseEntity.ok(
                familyService.getFamiliesByFamilyUnit(familyUnitId)
        );
    }

    // Update Family details.
    @PutMapping("/{id}")
    public ResponseEntity<FamilyResponse> updateFamily(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFamilyRequest request) {

        return ResponseEntity.ok(
                familyService.updateFamily(id, request)
        );
    }

    // Assign a Member as the Head of Family.
    @PatchMapping("/{familyId}/head/{memberId}")
    public ResponseEntity<FamilyResponse> assignHeadOfFamily(
            @PathVariable Long familyId,
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                familyService.assignHeadOfFamily(familyId, memberId)
        );
    }

    // Activate a Family.
    @PatchMapping("/{id}/activate")
    public ResponseEntity<FamilyResponse> activateFamily(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                familyService.activateFamily(id)
        );
    }

    // Deactivate a Family.
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<FamilyResponse> deactivateFamily(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                familyService.deactivateFamily(id)
        );
    }
}
