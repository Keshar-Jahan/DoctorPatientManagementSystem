package com.healthcare.doctorpatient.dto;

import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Schema(
        name = "Doctor Response",
        description = "Response object returned after doctor operations"
)
public class DoctorResponseDto {

    @Schema(
            description = "Unique Doctor ID",
            example = "1"
    )
    private Long id;

    @Schema(
            description = "Doctor Full Name",
            example = "Rahul Sharma"
    )
    private String name;

    @Schema(
            description = "Doctor Email Address",
            example = "rahul@gmail.com"
    )
    private String email;

    @Schema(
            description = "Doctor Mobile Number",
            example = "9876543210"
    )
    private String phoneNumber;

    @Schema(
            description = "Doctor City",
            example = "DELHI"
    )
    private City city;

    @Schema(
            description = "Doctor Specialization",
            example = "ENT"
    )
    private Speciality speciality;
}