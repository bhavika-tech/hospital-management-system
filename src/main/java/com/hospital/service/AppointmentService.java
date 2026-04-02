package com.hospital.service;

import java.util.List;

import com.hospital.model.Appointment;

public interface AppointmentService {
	Appointment bookAppointment(Appointment appointment);

    List<Appointment> getAllAppointments();

    void cancelAppointment(Long id);

}
