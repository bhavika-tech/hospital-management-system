package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;
@Service
public class PatientServiceImpl implements PatientService {
	private final PatientRepository repo;

    public PatientServiceImpl(PatientRepository repo) {
        this.repo = repo;
    }


	@Override
	public Patient savePatient(Patient patient) {
		// TODO Auto-generated method stub
		return repo.save(patient);
	}

	@Override
	public List<Patient> getAllPatients() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Patient getPatientById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public Patient updatePatient(Long id, Patient patient) {
		// TODO Auto-generated method stub
		Patient existing=getPatientById( id);
		
		existing.setName(patient.getName());
		existing.setAge(patient.getAge());
		existing.setGender(patient.getGender());
		existing.setDisease(patient.getDisease());
		return repo.save(existing);
	}

	@Override
	public void deletePatient(Long id) {
		repo.deleteById(id);
		
	}

}
