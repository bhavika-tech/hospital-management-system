package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.model.Appointment;
import com.hospital.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService{

	private final AppointmentRepository repo;
	
	public AppointmentServiceImpl(AppointmentRepository repo) {
		this.repo=repo;
	}
	@Override
	public Appointment bookAppointment(Appointment appointment) {
		appointment.setStatus("Booked");
		return repo.save(appointment);
	}

	@Override
	public List<Appointment> getAllAppointments() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public void cancelAppointment(Long id) {
		repo.deleteById(id);
		
	}

}
