package peaksoft.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot.entity.Hospital;
import peaksoft.springboot.service.HospitalService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/hospitals")
public class HospitalController {

    private final HospitalService hospitalService;

    // 📌 список госпиталей
    @GetMapping
    public String getAll(Model model) {
        List<Hospital> hospitals = hospitalService.findAll();

        Map<Long, Long> doctorCounts = new HashMap<>();
        Map<Long, Long> patientCounts = new HashMap<>();

        for (Hospital h : hospitals) {
            doctorCounts.put(h.getId(), hospitalService.countDoctors(h.getId()));
            patientCounts.put(h.getId(), hospitalService.countPatients(h.getId()));
        }

        model.addAttribute("hospitals", hospitals);
        model.addAttribute("doctorCounts", doctorCounts);
        model.addAttribute("patientCounts", patientCounts);

        return "hospital/hospitals";
    }

    // ➕ форма создания
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("hospital", new Hospital());
        return "hospital/hospital-form";
    }

    // 💾 save
    @PostMapping("/save")
    public String save(@ModelAttribute Hospital hospital) {
        hospitalService.save(hospital);
        return "redirect:/hospitals";
    }

    // ✏ edit
    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("hospital", hospitalService.findById(id));
        return "hospital/hospital-form";
    }

    // ❌ delete
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        hospitalService.delete(id);
        return "redirect:/hospitals";


    }
}
