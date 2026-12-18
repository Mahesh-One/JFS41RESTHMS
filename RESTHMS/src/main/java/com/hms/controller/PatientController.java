package com.hms.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hms.entity.Patient;
import com.hms.service.PatientService;
                                                     
@RestController
@RequestMapping("/hms/api/patient")
public class PatientController {
	
	private PatientService service;

	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	
	@PostMapping
	public ResponseEntity<?> savePatient(@RequestBody Patient patient){
		Patient obj = service.savePatient(patient);
		if(obj != null) {
			return new ResponseEntity<>("Patient saved Successfully...",HttpStatus.ACCEPTED);	
		}
		else {
			return new ResponseEntity<>("Error in saving patient....",HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	

}
