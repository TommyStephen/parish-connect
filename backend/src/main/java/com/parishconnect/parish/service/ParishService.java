
package com.parishconnect.parish.service;

import com.parishconnect.common.exception.ResourceNotFoundException;
import com.parishconnect.parish.dto.CreateParishRequest;
import com.parishconnect.parish.dto.ParishResponse;
import com.parishconnect.parish.entity.Parish;
import com.parishconnect.parish.repository.ParishRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.parishconnect.familyunit.repository.FamilyUnitRepository;

import java.util.List;

@Service
@Transactional
public class ParishService {

    private final ParishRepository parishRepository;
    private final FamilyUnitRepository familyUnitRepository;

    // Constructor injection
    public ParishService(ParishRepository parishRepository, FamilyUnitRepository familyUnitRepository) {
        this.parishRepository = parishRepository;
        this.familyUnitRepository = familyUnitRepository;
    }

    // Create a new Parish
    public ParishResponse createParish(CreateParishRequest request) {

        Parish parish = request.toEntity();

        Parish savedParish = parishRepository.save(parish);

        return ParishResponse.from(savedParish);
    }

    // Retrieve all Parishes
    @Transactional(readOnly = true)
    public List<ParishResponse> getAllParishes() {

        return parishRepository.findAll()
                .stream()
                .map(ParishResponse::from)
                .toList();
    }

    // Retrieve a Parish by ID
    @Transactional(readOnly = true)
    public ParishResponse getParishById(Long id) {

        Parish parish = findParishById(id);

        return ParishResponse.from(parish);
    }

    // Update Parish details
    public ParishResponse updateParish(
            Long id,
            CreateParishRequest request) {

        Parish parish = findParishById(id);

        parish.updateDetails(
                request.name(),
                request.address(),
                request.phone(),
                request.email()
        );

        Parish updatedParish = parishRepository.save(parish);

        return ParishResponse.from(updatedParish);
    }

    // Deactivate a Parish
    public ParishResponse deactivateParish(Long id) {

        Parish parish = findParishById(id);

        // Check whether this Parish contains any active Family Units.
        if (familyUnitRepository.existsByParishIdAndActiveTrue(id)) {
            throw new IllegalArgumentException(
                    "Cannot deactivate this Parish because it contains active Family Units. "
                            + "Deactivate all its Family Units first."
            );
        }

        parish.deactivate();

        return ParishResponse.from(parish);
    }

    // Activate a Parish
    public ParishResponse activateParish(Long id) {

        Parish parish = findParishById(id);

        parish.activate();

        return ParishResponse.from(parish);
    }

    // Find Parish or throw an exception
    private Parish findParishById(Long id) {

        return parishRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parish not found with ID: " + id
                        ));
    }
}
