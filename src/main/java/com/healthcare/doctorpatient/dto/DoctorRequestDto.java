package com.healthcare.doctorpatient.dto;

import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequestDto
{
	
	@NotBlank(message = "Doctor name is required")
	@Size(min = 3, message = "Doctor name must be at least 3 characters..")
	private String name;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email address")
	private String email;
	
	
	@NotBlank(message = "Phone number is required")
	 @Pattern(
	            regexp = "^[6-9]\\d{9}$",
	            message = "Phone number must be 10 digits"
	    )
	private String phoneNumber;
	
	@NotNull(message = "City is required")
	private City city;
	
	@NotNull(message = "Speciality is required")
	private Speciality speciality;
	
	
	
	
	
	 
}
