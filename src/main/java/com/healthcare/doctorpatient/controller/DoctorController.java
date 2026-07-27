package com.healthcare.doctorpatient.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    
    // for create doctors ...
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
    
    
    // for get all doctorls 
    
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
    
    
    
    // for get doctor this ID 
    @Operation(summary = "Get Doctor By ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Doctor found"),
            @ApiResponse(responseCode = "404", description = "Doctor not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id) 
    {

        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }
    
    
    
    
    // for update doctors :-
    
    
    @Operation(
            summary = "Update Doctor",
            description = "Update doctor details using doctor ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctor updated successfully"),
            @ApiResponse(responseCode = "404", description = "Doctor not found")
    })
    
    @PutMapping("{id}")
   public ResponseEntity<DoctorResponseDto> updateDoctor
   (@PathVariable Long id, @Valid @RequestBody DoctorRequestDto doctorRequestDto)
   {
	 DoctorResponseDto updatedDoctor = doctorService.updateDoctor(id, doctorRequestDto);
	 
	 return ResponseEntity.ok(updatedDoctor);
   }
    
    
    
    // for update doctor patch
    
    
    
    
    @Operation(
            summary = "Patch Doctor",
            description = "Partially update doctor details using doctor ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctor updated successfully"),
            @ApiResponse(responseCode = "404", description = "Doctor not found")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> patchDoctor(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {

        DoctorResponseDto doctorResponseDto = doctorService.patchDoctor(id, updates);

        return ResponseEntity.ok(doctorResponseDto);
    }
   
    
    // delete doctor
    
    
    @Operation(
            summary = "Delete Doctor",
            description = "Delete doctor by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Doctor deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Doctor not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id)
    {	
    	doctorService.deleteDoctor(id);
    	 return ResponseEntity.ok("Doctor deleted successfully.");
    }
    

}