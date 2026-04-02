package com.hospital.service;

import java.util.List;

import com.hospital.model.Patient;

public interface PatientService {
	
	Patient savePatient(Patient patient);
	
	List<Patient> getAllPatients();
	
	Patient getPatientById(Long id);
	
	Patient updatePatient(Long id,Patient patient);
	
	void deletePatient(Long id);
	

}
