package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hospital.model.Appointment;
import com.hospital.service.AppointmentService;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments", service.getAllAppointments());
        return "appointments";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("pageTitle", "Add Appointment");
        return "add-appointment";
    }
    @PostMapping("/save")
    public String saveAppointment(@ModelAttribute Appointment appointment) {
        service.bookAppointment(appointment); // Works for both
        return "redirect:/appointments";
    }

    @GetMapping("/book")
    public String bookPage(Model model) {
        model.addAttribute("appointment", new Appointment());
        return "book-appointment";
    }

    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Appointment appointment , RedirectAttributes redirectAttributes) {
        service.bookAppointment(appointment);
        redirectAttributes.addFlashAttribute("successMessage", "Appointment booked successfully!");
        return "redirect:/appointments/book";
    }
    

    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id) {
        service.cancelAppointment(id);
        return "redirect:/appointments";
    }
}