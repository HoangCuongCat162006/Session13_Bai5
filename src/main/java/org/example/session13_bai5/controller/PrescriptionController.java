package org.example.session13_bai5.controller;

import org.example.session13_bai5.dto.PrescriptionDetailForm;
import org.example.session13_bai5.dto.PrescriptionForm;
import org.example.session13_bai5.service.PrescriptionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @GetMapping
    public String listPrescriptions(@RequestParam(value = "patientCode", required = false) String patientCode,
                                    Model model) {
        model.addAttribute("prescriptions", prescriptionService.findAll(patientCode));
        model.addAttribute("patientCode", patientCode);
        return "prescriptions/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        PrescriptionForm form = new PrescriptionForm();

        for (int i = 0; i < 3; i++) {
            form.getDetails().add(new PrescriptionDetailForm());
        }

        model.addAttribute("prescriptionForm", form);
        model.addAttribute("medicines", prescriptionService.getAllMedicines());
        return "prescriptions/add";
    }

    @PostMapping("/save")
    public String savePrescription(@ModelAttribute("prescriptionForm") PrescriptionForm form, Model model) {
        String error = prescriptionService.savePrescription(form);

        if (error != null) {
            model.addAttribute("errorMessage", error);
            model.addAttribute("medicines", prescriptionService.getAllMedicines());
            return "prescriptions/add";
        }

        return "redirect:/prescriptions";
    }

    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/prescriptions";
    }
}