
package com.parishconnect.family.service;

import com.parishconnect.family.dto.CreateFamilyRequest;
import com.parishconnect.family.dto.FamilyResponse;
import com.parishconnect.family.dto.UpdateFamilyRequest;
import com.parishconnect.family.entity.Family;
import com.parishconnect.family.repository.FamilyRepository;
import com.parishconnect.familyunit.entity.FamilyUnit;
import com.parishconnect.familyunit.repository.FamilyUnitRepository;
import com.parishconnect.common.exception.ResourceNotFoundException;

import com.parishconnect.member.entity.Member;
import com.parishconnect.member.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class FamilyService {

    private final FamilyRepository familyRepository;
    private final FamilyUnitRepository familyUnitRepository;
    private final MemberRepository memberRepository;

    // Constructor injection.
    public FamilyService(
            FamilyRepository familyRepository,
            FamilyUnitRepository familyUnitRepository,
            MemberRepository memberRepository) {

        this.familyRepository = familyRepository;
        this.familyUnitRepository = familyUnitRepository;
        this.memberRepository = memberRepository;
    }

    // Create a new Family.
    public FamilyResponse createFamily(CreateFamilyRequest request) {

        FamilyUnit familyUnit = familyUnitRepository
                .findById(request.familyUnitId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Family Unit not found with ID: "
                                + request.familyUnitId()
                ));

        if (!familyUnit.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot create a Family under an inactive Family Unit."
            );
        }

        Family family = new Family(
                familyUnit,
                request.phoneNumber(),
                request.address()
        );

        Family savedFamily = familyRepository.save(family);

        return toResponse(savedFamily);
    }

    // Retrieve all Families.
    @Transactional(readOnly = true)
    public List<FamilyResponse> getAllFamilies() {

        return familyRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Retrieve Families belonging to a particular Family Unit.
    @Transactional(readOnly = true)
    public List<FamilyResponse> getFamiliesByFamilyUnit(Long familyUnitId) {

        if (!familyUnitRepository.existsById(familyUnitId)) {
            throw new ResourceNotFoundException(
                    "Family Unit not found with ID: " + familyUnitId
            );
        }

        return familyRepository.findByFamilyUnitId(familyUnitId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Retrieve a Family by ID.
    @Transactional(readOnly = true)
    public FamilyResponse getFamilyById(Long id) {

        Family family = findFamilyById(id);

        return toResponse(family);
    }

    // Find a Family or throw an exception.
    private Family findFamilyById(Long id) {

        return familyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Family not found with ID: " + id
                ));
    }

    // Convert Family entity into FamilyResponse DTO.
    private FamilyResponse toResponse(Family family) {

        return new FamilyResponse(
                family.getId(),

                family.getFamilyUnit().getId(),
                family.getFamilyUnit().getName(),

                family.getHeadOfFamily() != null
                        ? family.getHeadOfFamily().getId()
                        : null,

                family.getHeadOfFamily() != null
                        ? family.getHeadOfFamily().getName()
                        : null,

                family.getPhoneNumber(),
                family.getAddress(),

                family.isActive(),

                family.getCreatedAt(),
                family.getUpdatedAt()
        );
    }

    public FamilyResponse updateFamily(Long id, UpdateFamilyRequest request) {

        Family family = findFamilyById(id);

        if (request.phoneNumber() != null) {
            family.changePhoneNumber(request.phoneNumber());
        }

        if (request.address() != null) {
            family.changeAddress(request.address());
        }
    /* notice that we are not calling the repository save method
    * the @Transactional annotation at the class level is the reason
    *   1. Spring prepares to commit the transaction.
        2. Hibernate checks managed entities for changes.
        3. It detects the modified Family.
        4. Hibernate generates the necessary SQL UPDATE statement.
        5. The transaction commits to MySQL. */
        return toResponse(family);
    }
    public FamilyResponse assignHeadOfFamily(Long familyId, Long memberId) {

        Family family = findFamilyById(familyId);

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Member not found with ID: " + memberId
                ));
        family.assignHeadOfFamily(member);
        return toResponse(family);
    }

    // Activate a Family.
    public FamilyResponse activateFamily(Long id) {

        Family family = findFamilyById(id);

        // A Family cannot be active under an inactive Family Unit.
        if (!family.getFamilyUnit().isActive()) {
            throw new IllegalArgumentException(
                    "Cannot activate this Family because its Family Unit is inactive."
            );
        }

        family.activate();

        return toResponse(family);
    }
    public FamilyResponse deactivateFamily(Long id) {

        Family family = findFamilyById(id);
        family.deactivate();
        return toResponse(family);
    }

}
