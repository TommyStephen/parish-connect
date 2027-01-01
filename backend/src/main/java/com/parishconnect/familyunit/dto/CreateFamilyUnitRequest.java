package com.parishconnect.familyunit.dto;

import com.parishconnect.familyunit.entity.FamilyUnit;
import com.parishconnect.parish.entity.Parish;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateFamilyUnitRequest(
        Long parishId,

        @NotBlank(message = "Family Unit name is required")
        @Size(max = 150)
        String name,

        @NotNull(message = "Family Unit number is required")
        @Positive(message = "Family Unit number must be positive")
        Integer number
) {
    public FamilyUnit toEntity(Parish parish) {
        return new FamilyUnit(parish, name, number);
    }
}
