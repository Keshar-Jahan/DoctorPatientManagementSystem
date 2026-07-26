package com.healthcare.doctorpatient.dto;

import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponseDto 
{
	
	
	private Long id;

    private String name;

    private String email;

    private String phoneNumber;

    private City city;

    private Speciality speciality;
}
