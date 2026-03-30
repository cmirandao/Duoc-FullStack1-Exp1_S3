package com.semana3.med_appointment.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.semana3.med_appointment.models.MedicalAppointment;
import com.semana3.med_appointment.services.MedicalService;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class MedicalController {
    @Autowired
    private MedicalService citaService;

    // 1. Get disponibility
    @GetMapping("/disponibilidad")
    public List<MedicalAppointment> obtenerDisponibilidad() {
        return citaService.checkDisponibility();
    }

    // 2. New appointment
    @GetMapping("/programar")
    public String makeAptm(
            @RequestParam String patient,
            @RequestParam String specialist,
            @RequestParam String dateAptm,
            @RequestParam String timeAptm) {
        return citaService.makeAppointment(patient, specialist, dateAptm, timeAptm);
    }

    // 3. Delete appointment
    @GetMapping("/cancelar/{id}")
    public String deleteAptm(@PathVariable Long id) {
        return citaService.deleteAppointment(id);
    }
}
