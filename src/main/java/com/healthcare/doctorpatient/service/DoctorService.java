package com.healthcare.doctorpatient.service;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;

public interface DoctorService 
{
	DoctorResponseDto addDoctor(DoctorRequestDto doctorRequestDto);
}
