package peaksoft.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot.entity.Doctor;
import peaksoft.springboot.service.DoctorService;

@Controller
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("doctors", doctorService.findAll());
        return "doctor/doctors";
    }

    @GetMapping("/new")
    public String create(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor/add-doctor";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute Doctor doctor,
            @RequestParam Long hospitalId,
            @RequestParam Long departmentId
    ) {
        doctorService.save(doctor, hospitalId, departmentId);
        return "redirect:/doctors";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        doctorService.delete(id);
        return "redirect:/doctors";
    }
}