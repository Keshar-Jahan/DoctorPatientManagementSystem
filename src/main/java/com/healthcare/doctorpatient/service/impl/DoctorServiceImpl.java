package com.healthcare.doctorpatient.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.healthcare.doctorpatient.dto.DoctorRequestDto;
import com.healthcare.doctorpatient.dto.DoctorResponseDto;
import com.healthcare.doctorpatient.entity.Doctor;
import com.healthcare.doctorpatient.exception.DuplicateResourceException;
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
		                "Doctor already exists with email : " + doctorRequestDto.getEmail());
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
	
	
	
	
}
