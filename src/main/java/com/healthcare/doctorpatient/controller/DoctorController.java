package com.healthcare.doctorpatient.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;
import com.healthcare.doctorpatient.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController 
{
	private final DoctorService doctorService;
	
	public DoctorController(DoctorService doctorService)
	{
	    this.doctorService = doctorService;
	}
	
	

	 @PostMapping
	    public ResponseEntity<DoctorResponseDto> addDoctor(
	            @Valid @RequestBody DoctorRequestDto doctorRequestDto) 
	 {
		 

	        DoctorResponseDto response = doctorService.addDoctor(doctorRequestDto);

	        return new ResponseEntity<>(response, HttpStatus.CREATED);
	    }
	
	
	
	
}
