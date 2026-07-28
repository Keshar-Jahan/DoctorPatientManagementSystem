package com.healthcare.doctorpatient.service;

import java.util.List;
import java.util.Map;


import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;
import com.healthcare.doctorpatient.entity.Doctor;
import com.healthcare.doctorpatient.enums.City;


public interface DoctorService 
{
	DoctorResponseDto addDoctor(DoctorRequestDto doctorRequestDto);
	
	   List<DoctorResponseDto> getAllDoctors();
	   
	   DoctorResponseDto getDoctorById(Long id);
	   
	   DoctorResponseDto updateDoctor(Long id, DoctorRequestDto doctorRequestDto);
	   
	   DoctorResponseDto patchDoctor(Long id, Map<String, Object> updates);
	   
	   void deleteDoctor(Long id);
	   
	   DoctorResponseDto getDoctorByEmail(String email);
	   
	   List<DoctorResponseDto> findByCity(City city);
	   
	   
}





