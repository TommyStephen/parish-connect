
package com.parishconnect.parish.dto;

import com.parishconnect.parish.entity.Parish;

import java.time.Instant;

public record ParishResponse(

        Long id,
        String name,
        String address,
        String phone,
        String email,
        boolean active,
        Instant createdAt,
        Instant updatedAt

) {

    public static ParishResponse from(Parish parish) {

        return new ParishResponse(
                parish.getId(),
                parish.getName(),
                parish.getAddress(),
                parish.getPhone(),
                parish.getEmail(),
                parish.isActive(),
                parish.getCreatedAt(),
                parish.getUpdatedAt()
        );
    }
}
