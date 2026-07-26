package com.healthcare.doctorpatient.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;
import com.healthcare.doctorpatient.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(
        name = "Doctor API",
        description = "Operations related to Doctor Management"
)
@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @Operation(
            summary = "Add New Doctor",
            description = "Creates a new doctor in the system using the provided doctor details."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Doctor created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error"
            )
    })
    @PostMapping
    public ResponseEntity<DoctorResponseDto> addDoctor(
            @Valid @RequestBody DoctorRequestDto doctorRequestDto) {

        DoctorResponseDto response = doctorService.addDoctor(doctorRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    
    
    
    @Operation(
            summary = "Get All Doctors",
            description = "Retrieve all registered doctors."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctors fetched successfully"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors() {

        List<DoctorResponseDto> doctors = doctorService.getAllDoctors();

        return ResponseEntity.ok(doctors);
    }

}