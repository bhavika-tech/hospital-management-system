package com.hospital.restcontroller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.hospital.model.Appointment;
import com.hospital.service.AppointmentService;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentRestController {

    private final AppointmentService service;

    public AppointmentRestController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment book(@RequestBody Appointment appointment) {
        return service.bookAppointment(appointment);
    }

    @GetMapping
    public List<Appointment> getAll() {
        return service.getAllAppointments();
    }

    @DeleteMapping("/{id}")
    public String cancel(@PathVariable Long id) {
        service.cancelAppointment(id);
        return "Appointment cancelled";
    }
}