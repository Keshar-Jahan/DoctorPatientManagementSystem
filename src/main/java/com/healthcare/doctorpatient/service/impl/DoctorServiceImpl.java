package com.healthcare.doctorpatient.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;
import com.healthcare.doctorpatient.entity.Doctor;
import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;
import com.healthcare.doctorpatient.exception.DuplicateResourceException;
import com.healthcare.doctorpatient.exception.ResourceNotFoundException;
import com.healthcare.doctorpatient.repository.DoctorRepository;
import com.healthcare.doctorpatient.service.DoctorService;

@Service
public class DoctorServiceImpl implements DoctorService
{

	private final DoctorRepository doctorRepository;
	private final ModelMapper modelMapper;

	public DoctorServiceImpl(DoctorRepository doctorRepository,
            ModelMapper modelMapper) 
			{
			this.doctorRepository = doctorRepository;
			this.modelMapper = modelMapper;
			}

	
	
	
	@Override
	public DoctorResponseDto addDoctor(DoctorRequestDto doctorRequestDto)
	{

		
		  if (doctorRepository.existsByEmail(doctorRequestDto.getEmail())) 
		  {
			  throw new DuplicateResourceException(
		                "Doctor with email '" + doctorRequestDto.getEmail() + "' already exists.");
		    }
		  
	    Doctor doctor = modelMapper.map(doctorRequestDto, Doctor.class);

	    Doctor savedDoctor = doctorRepository.save(doctor);

	    return modelMapper.map(savedDoctor, DoctorResponseDto.class);
	}




	@Override
	public List<DoctorResponseDto> getAllDoctors() 
	{
		   List<Doctor> doctors = doctorRepository.findAll();
		   
		return doctors.stream().map(doctor -> modelMapper.map
				(doctor, DoctorResponseDto.class)).toList();
	}




	@Override
	public DoctorResponseDto getDoctorById(Long id) {

	    Doctor doctor = doctorRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Doctor not found with id : " + id));

	    return modelMapper.map(doctor, DoctorResponseDto.class);
	}




	@Override
	public DoctorResponseDto updateDoctor(Long id, DoctorRequestDto doctorRequestDto)
	{
		 Doctor doctor = doctorRepository.findById(id)
		            .orElseThrow(() ->
		                    new ResourceNotFoundException("Doctor not found with id : " + id));
		 
		 // Duplicate email check
		    if (!doctor.getEmail().equals(doctorRequestDto.getEmail())
		            && doctorRepository.existsByEmail(doctorRequestDto.getEmail()))
		    {

		        throw new DuplicateResourceException(
		                "Doctor with email '" +
		                        doctorRequestDto.getEmail() +
		                        "' already exists.");
		    }
		 
		 doctor.setName(doctorRequestDto.getName());
		 doctor.setEmail(doctorRequestDto.getEmail());
		 doctor.setCity(doctorRequestDto.getCity());
		 doctor.setPhoneNumber(doctorRequestDto.getPhoneNumber());
		 doctor.setSpeciality(doctorRequestDto.getSpeciality());
		 
		 Doctor updateDoctor = doctorRepository.save(doctor);
		 

		return modelMapper.map(updateDoctor, DoctorResponseDto.class);
	}




	
	// patch doctor updatation
	@Override
	public DoctorResponseDto patchDoctor(Long id, Map<String, Object> updates) {

	    // Find doctor in database
	    Doctor doctor = doctorRepository.findById(id)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Doctor not found with id : " + id));

	    // Update only the fields present in request

	    if (updates.containsKey("name")) {
	        doctor.setName((String) updates.get("name"));
	    }

	    if (updates.containsKey("phoneNumber")) {
	        doctor.setPhoneNumber((String) updates.get("phoneNumber"));
	    }

	    if (updates.containsKey("city")) {
	        doctor.setCity(
	                City.valueOf(((String) updates.get("city")).toUpperCase()));
	    }

	    if (updates.containsKey("speciality")) {
	        doctor.setSpeciality(
	                Speciality.valueOf(((String) updates.get("speciality")).toUpperCase()));
	    }

	    if (updates.containsKey("email")) {

	        String newEmail = (String) updates.get("email");

	        // Check duplicate email only if email is changed
	        if (!doctor.getEmail().equalsIgnoreCase(newEmail)
	                && doctorRepository.existsByEmail(newEmail)) {

	            throw new DuplicateResourceException(
	                    "Doctor with email '" + newEmail + "' already exists.");
	        }

	        doctor.setEmail(newEmail);
	    }

	    // Save updated doctor
	    Doctor updatedDoctor = doctorRepository.save(doctor);

	    // Convert Entity to DTO
	    return modelMapper.map(updatedDoctor, DoctorResponseDto.class);
	}



	@Override
	public void deleteDoctor(Long id) 
	{
		// find the doctor in database
		  Doctor doctor = doctorRepository.findById(id)
		            .orElseThrow(() ->
		                    new ResourceNotFoundException("Doctor not found with id : " + id));
		  
		  // Delete doctor
		    doctorRepository.delete(doctor);
		  
		
		
	}




	@Override
	public DoctorResponseDto getDoctorByEmail(String email) 
	{
		Doctor doctor = doctorRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException(
	                            "Doctor not found with email : " + email));
		
		
		 return modelMapper.map(doctor, DoctorResponseDto.class);
	}




	@Override
	public List<DoctorResponseDto> findByCity(City city) {

	    // Find doctors by city
	    List<Doctor> doctors = doctorRepository.findByCity(city);

	    // Check if any doctor exists in the city
	    if (doctors.isEmpty()) {
	        throw new ResourceNotFoundException(
	                "No doctors found in city : " + city);
	    }

	    // Convert Entity to DTO
	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
	            .toList();
	}




	
	
	 
	
	
}
