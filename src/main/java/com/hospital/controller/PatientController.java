package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@Controller
@RequestMapping("/patients")
public class PatientController {
	 private final PatientService service;

	    public PatientController(PatientService service) {
	        this.service = service;
	    }
	    
	    @GetMapping
	    public String listPatients(Model model) {
	    	model.addAttribute("patients",service.getAllPatients());
			return "patients";
	    	
	    }
	    // ADD FORM
	    @GetMapping("/add")
	    public String showAddPatientForm(Model model) {
	        model.addAttribute("patient", new Patient());
	        return "add-patient";
	    }
	 // SAVE
	    @PostMapping("/save")
	    public String savePatient(@ModelAttribute Patient patient) {
	        service.savePatient(patient);
	        return "redirect:/patients";
	    }
	    @GetMapping("/edit/{id}")
	    public String editPatient(@PathVariable Long id, Model model) {
	        model.addAttribute("patient", service.getPatientById(id));
	        return "edit-patient";
	    }

	    @PostMapping("/update/{id}")
	    public String updatePatient(@PathVariable Long id,
	                                @ModelAttribute Patient patient) {
	        service.updatePatient(id, patient);
	        return "redirect:/patients";
	    }

	    @GetMapping("/delete/{id}")
	    public String deletePatient(@PathVariable Long id) {
	        service.deletePatient(id);
	        return "redirect:/patients";
	    }

}
