package com.healthcare.doctorpatient.service;

import java.util.List;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;

public interface DoctorService 
{
	DoctorResponseDto addDoctor(DoctorRequestDto doctorRequestDto);
	
	   List<DoctorResponseDto> getAllDoctors();
}
