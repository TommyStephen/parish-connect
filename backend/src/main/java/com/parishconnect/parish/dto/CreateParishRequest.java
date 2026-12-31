
package com.parishconnect.parish.dto;

import com.parishconnect.parish.entity.Parish;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateParishRequest(

        @NotBlank(message = "Parish name is required")
        @Size(max = 150, message = "Parish name cannot exceed 150 characters")
        String name,

        @NotBlank(message = "Parish address is required")
        @Size(max = 500, message = "Parish address cannot exceed 500 characters")
        String address,

        @Size(max = 20, message = "Phone number cannot exceed 20 characters")
        String phone,

        @Email(message = "Please provide a valid email address")
        @Size(max = 254, message = "Email cannot exceed 254 characters")
        String email

) {

        public Parish toEntity() {
                return new Parish(name, address, phone, email);
        }
}
