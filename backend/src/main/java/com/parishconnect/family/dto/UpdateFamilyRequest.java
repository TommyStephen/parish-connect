package com.parishconnect.family.dto;

import jakarta.validation.constraints.Size;

public record UpdateFamilyRequest(

        @Size(max = 20, message = "Phone number cannot exceed 20 characters.")
        String phoneNumber,

        @Size(max = 500, message = "Address cannot exceed 500 characters.")
        String address

) {
}