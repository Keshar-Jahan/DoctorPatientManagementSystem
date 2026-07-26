package com.healthcare.doctorpatient.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.healthcare.doctorpatient.entity.Doctor;
import com.healthcare.doctorpatient.enums.City;
import com.healthcare.doctorpatient.enums.Speciality;

public interface DoctorRepository extends JpaRepository<Doctor, Long>
{

	
	
	Optional<Doctor> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Doctor> findByCity(City city);

    List<Doctor> findBySpeciality(Speciality speciality);

    List<Doctor> findByCityAndSpeciality(City city,
                                         Speciality speciality);
}
