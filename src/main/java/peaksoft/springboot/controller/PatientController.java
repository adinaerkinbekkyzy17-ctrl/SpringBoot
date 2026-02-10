package peaksoft.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot.entity.Patient;
import peaksoft.springboot.service.PatientService;

@Controller
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    // 📋 list
    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("patients", patientService.findAll());
        return "patient/patients";
    }

    // ➕ form
    @GetMapping("/new")
    public String create(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient/add-patient";
    }

    // 💾 save
    @PostMapping("/save")
    public String save(
            @ModelAttribute Patient patient,
            @RequestParam Long hospitalId
    ) {
        patientService.save(patient, hospitalId);
        return "redirect:/patients";
    }

    // ❌ delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        patientService.delete(id);
        return "redirect:/patients";
    }
}
