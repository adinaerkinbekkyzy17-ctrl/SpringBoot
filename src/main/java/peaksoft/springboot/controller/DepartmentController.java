package peaksoft.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import peaksoft.springboot.entity.Department;
import peaksoft.springboot.entity.Hospital;
import peaksoft.springboot.service.DepartmentService;
import peaksoft.springboot.service.HospitalService;

@Controller
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;
    private final HospitalService hospitalService;

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("departments", departmentService.findAll());
        return "department/departments";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("hospitals", hospitalService.findAll());
        return "department/department-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Department department,
                       @RequestParam("hospitalId") Long hospitalId) {

        Hospital hospital = hospitalService.findById(hospitalId);
        department.setHospital(hospital);

        departmentService.save(department);
        return "redirect:/departments";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        departmentService.delete(id);
        return "redirect:/departments";
    }
}