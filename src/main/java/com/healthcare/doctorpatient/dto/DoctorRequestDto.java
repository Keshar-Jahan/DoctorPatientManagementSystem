package com.healthcare.doctorpatient.dto;

import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(
        name = "Doctor Request",
        description = "Request object used to register a new doctor"
)
public class DoctorRequestDto {

    @Schema(
            description = "Doctor Full Name",
            example = "Rahul Sharma",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Doctor name is required")
    private String name;

    @Schema(
            description = "Doctor Email Address",
            example = "rahul@gmail.com",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Email(message = "Please provide a valid email address")
    @NotBlank(message = "Email is required")
    private String email;

    @Schema(
            description = "10-digit Mobile Number",
            example = "9876543210",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Pattern(
            regexp = "^[6-9]\\d{9}$",
            message = "Phone number must be 10 digits and start with 6-9"
    )
    private String phoneNumber;

    @Schema(
            description = "City where the doctor practices",
            example = "DELHI",
            allowableValues = {
                    "DELHI",
                    "NOIDA",
                    "FARIDABAD"
            },
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "City is required")
    private City city;

    @Schema(
            description = "Doctor Specialization",
            example = "ENT",
            allowableValues = {
                    "ENT",
                    "ORTHOPEDIC",
                    "GYNECOLOGIST",
                    "DERMATOLOGIST"
            },
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Speciality is required")
    private Speciality speciality;
}