package com.parishconnect.familyunit.dto;

import com.parishconnect.familyunit.entity.FamilyUnit;

import java.time.Instant;

public record FamilyUnitResponse(
        Long id,
        Long parishId,
        String parishName,
        String name,
        Integer number,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {
    public static FamilyUnitResponse from(FamilyUnit familyUnit) {
        return new FamilyUnitResponse(
                familyUnit.getId(),
                familyUnit.getParish().getId(),
                familyUnit.getParish().getName(),
                familyUnit.getName(),
                familyUnit.getNumber(),
                familyUnit.isActive(),
                familyUnit.getCreatedAt(),
                familyUnit.getUpdatedAt()
        );
    }
}