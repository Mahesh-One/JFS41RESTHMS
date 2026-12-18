package com.hms.service;

import org.springframework.stereotype.Service;

import com.hms.entity.Doctor;
import com.hms.entity.Patient;
import com.hms.repository.PatientRepository;

@Service
public class PatientService {
	
	private PatientRepository repository ;

	public PatientService(PatientRepository repository) {
		super();
		this.repository = repository;
	}
	
	public Patient savePatient(Patient patient) {
		
		return repository.save(patient);
	}

	

}
