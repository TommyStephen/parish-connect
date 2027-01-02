
package com.parishconnect.familyunit.service;

import com.parishconnect.common.exception.DuplicateResourceException;
import com.parishconnect.family.repository.FamilyRepository;
import com.parishconnect.familyunit.dto.CreateFamilyUnitRequest;
import com.parishconnect.familyunit.dto.FamilyUnitResponse;
import com.parishconnect.familyunit.entity.FamilyUnit;
import com.parishconnect.familyunit.repository.FamilyUnitRepository;
import com.parishconnect.parish.entity.Parish;
import com.parishconnect.parish.repository.ParishRepository;
import com.parishconnect.common.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FamilyUnitService {

    private final FamilyUnitRepository familyUnitRepository;
    private final ParishRepository parishRepository;
    private final FamilyRepository familyRepository;

    public FamilyUnitService(
            FamilyUnitRepository familyUnitRepository,
            ParishRepository parishRepository, FamilyRepository familyRepository) {
        this.familyUnitRepository = familyUnitRepository;
        this.parishRepository = parishRepository;
        this.familyRepository = familyRepository;
    }

    // Create a Family Unit under an existing Parish.
    public FamilyUnitResponse createFamilyUnit(CreateFamilyUnitRequest request) {

        Parish parish = findParishById(request.parishId());

        if (!parish.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot create a Family Unit under an inactive Parish."
            );
        }

        // Check for duplicate Family Unit name within this Parish.
        if (familyUnitRepository.existsByParishIdAndName(
                parish.getId(), request.name())) {

            throw new DuplicateResourceException(
                    "Family Unit name '" + request.name()
                            + "' already exists in this Parish."
            );
        }

        // Check for duplicate Family Unit number within this Parish.
        if (familyUnitRepository.existsByParishIdAndNumber(
                parish.getId(), request.number())) {

            throw new DuplicateResourceException(
                    "Family Unit number " + request.number()
                            + " already exists in this Parish."
            );
        }

        FamilyUnit familyUnit = request.toEntity(parish);

        FamilyUnit savedFamilyUnit = familyUnitRepository.save(familyUnit);

        return FamilyUnitResponse.from(savedFamilyUnit);
    }

    // Retrieve all Family Units.
    @Transactional(readOnly = true)
    public List<FamilyUnitResponse> getAllFamilyUnits() {

        return familyUnitRepository.findAll()
                .stream()
                .map(FamilyUnitResponse::from)
                .toList();
    }

    // Retrieve Family Units belonging to a particular Parish.
    @Transactional(readOnly = true)
    public List<FamilyUnitResponse> getFamilyUnitsByParish(Long parishId) {

        // Verify that the Parish exists.
        findParishById(parishId);

        return familyUnitRepository.findByParishId(parishId)
                .stream()
                .map(FamilyUnitResponse::from)
                .toList();
    }

    // Retrieve a Family Unit by its ID.
    @Transactional(readOnly = true)
    public FamilyUnitResponse getFamilyUnitById(Long id) {

        FamilyUnit familyUnit = findFamilyUnitById(id);

        return FamilyUnitResponse.from(familyUnit);
    }

    // Update the name and number of a Family Unit.
    public FamilyUnitResponse updateFamilyUnit(
            Long id,
            CreateFamilyUnitRequest request) {

        FamilyUnit familyUnit = findFamilyUnitById(id);

        // Ensure the Family Unit belongs to the supplied Parish.
        if (!familyUnit.getParish().getId().equals(request.parishId())) {
            throw new IllegalArgumentException(
                    "Family Unit does not belong to the specified Parish."
            );
        }

        Long parishId = familyUnit.getParish().getId();

        // Check whether another Family Unit uses the requested name.
        if (familyUnitRepository.existsByParishIdAndNameAndIdNot(
                parishId, request.name(), id)) {

            throw new DuplicateResourceException(
                    "Family Unit name '" + request.name()
                            + "' already exists in this Parish."
            );
        }

        // Check whether another Family Unit uses the requested number.
        if (familyUnitRepository.existsByParishIdAndNumberAndIdNot(
                parishId, request.number(), id)) {

            throw new DuplicateResourceException(
                    "Family Unit number " + request.number()
                            + " already exists in this Parish."
            );
        }

        familyUnit.updateDetails(request.name(), request.number());

        return FamilyUnitResponse.from(familyUnit);
    }

    // Deactivate a Family Unit.
    public FamilyUnitResponse deactivateFamilyUnit(Long id) {

        FamilyUnit familyUnit = findFamilyUnitById(id);

        // Check whether this Family Unit contains any active Families.
        if (familyRepository.existsByFamilyUnitIdAndActiveTrue(id)) {
            throw new IllegalArgumentException(
                    "Cannot deactivate this Family Unit because it contains active Families. "
                            + "Deactivate all its Families first."
            );
        }

        familyUnit.deactivate();

        return FamilyUnitResponse.from(familyUnit);
    }

    // Activate a Family Unit.
    public FamilyUnitResponse activateFamilyUnit(Long id) {

        FamilyUnit familyUnit = findFamilyUnitById(id);

        // A Family Unit cannot be active under an inactive Parish.
        if (!familyUnit.getParish().isActive()) {
            throw new IllegalArgumentException(
                    "Cannot activate this Family Unit because its Parish is inactive."
            );
        }
        familyUnit.activate();
        return FamilyUnitResponse.from(familyUnit);
    }

    // Find a Parish or throw an exception if it does not exist.
    private Parish findParishById(Long parishId) {

        return parishRepository.findById(parishId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parish not found with ID: " + parishId));
    }

    // Find a Family Unit or throw an exception if it does not exist.
    private FamilyUnit findFamilyUnitById(Long id) {

        return familyUnitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Family Unit not found with ID: " + id));
    }


}
