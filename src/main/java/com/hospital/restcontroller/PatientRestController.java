package com.hospital.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@RestController
@RequestMapping("api/patients")
public class PatientRestController {
	private final PatientService service;
	
	public PatientRestController(PatientService service) {
		this.service=service;
	}
	
	@PostMapping
	public Patient save(@RequestBody Patient patient) {
		return service.savePatient(patient);
		
	}
	
	@GetMapping
	public List<Patient> getAll(){
		return service.getAllPatients();
		
	}
	
	@GetMapping("/{id}")
	public Patient getById(@PathVariable Long id) {
		return service.getPatientById(id);
		
	}
	
	@PutMapping("/{id}")
	public Patient update(@PathVariable Long id,@RequestBody Patient patient)
	{
		return service.updatePatient(id, patient);
		
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		 service.deletePatient(id);
		 return "Patient delete Successfully";
		 
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
