package peaksoft.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot.entity.Appointment;
import peaksoft.springboot.service.*;

@Controller
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final HospitalService hospitalService;
    private final DoctorService doctorService;
    private final PatientService patientService;
    private final DepartmentService departmentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("appointments", appointmentService.findAll());
        return "appointment/appointments";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("hospitals", hospitalService.findAll());
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("patients", patientService.findAll());
        model.addAttribute("departments", departmentService.findAll());
        return "appointment/appointment-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Appointment appointment,
                       @RequestParam Long hospitalId,
                       @RequestParam Long doctorId,
                       @RequestParam Long patientId,
                       @RequestParam Long departmentId) {

        appointmentService.save(appointment, hospitalId, doctorId, patientId, departmentId);
        return "redirect:/appointments";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        appointmentService.delete(id);
        return "redirect:/appointments";
    }
}