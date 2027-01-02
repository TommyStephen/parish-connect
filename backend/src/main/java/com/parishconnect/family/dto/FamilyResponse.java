package com.parishconnect.family.dto;

import java.time.Instant;

public record FamilyResponse(

        Long id,

        Long familyUnitId,
        String familyUnitName,

        Long headOfFamilyId,
        String headOfFamilyName,

        String phoneNumber,
        String address,

        boolean active,

        Instant createdAt,
        Instant updatedAt

) {
}

