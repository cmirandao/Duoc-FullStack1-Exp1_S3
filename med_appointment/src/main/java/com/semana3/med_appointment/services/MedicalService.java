package com.semana3.med_appointment.services;

import com.semana3.med_appointment.models.MedicalAppointment;
import com.semana3.med_appointment.repositories.MedicalRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MedicalService {
    @Autowired
    private MedicalRepository repository;

    public List<MedicalAppointment> checkDisponibility() {
        return repository.findAll().stream()
                .filter(MedicalAppointment::isActive)
                .collect(Collectors.toList());
    }

    public String makeAppointment(String patient, String specialist, String dateAptm, String timeAptm) {
        // Validaciones
        if (patient.isEmpty() || specialist.isEmpty() || dateAptm.isEmpty() || timeAptm.isEmpty()) {
            return "Error: Todos los campos son obligatorios.";
        }

        try {
            LocalDate dateMedAptm = LocalDate.parse(dateAptm); // Espera formato YYYY-MM-DD
            LocalDate toDay = LocalDate.now();

            if (dateMedAptm.isBefore(toDay)) {
                return "Error: No se pueden programar citas para fechas pasadas (Hoy es " + toDay + ").";
            }
        } catch (DateTimeParseException e) {
            return "Error: Formato de fecha inválido. Use YYYY-MM-DD (Ej: 2026-03-30).";
        }

        List<MedicalAppointment> allAppointments = repository.findAll();

        boolean timeTaken = allAppointments.stream()
                .anyMatch(c -> c.isActive() &&
                        c.getDateAptm().equals(dateAptm) &&
                        c.getTimeAptm().equals(timeAptm));

        if (timeTaken) {
            return "Error: El horario ya está ocupado.";
        }

        // Guardar a través del repositorio
        repository.save(new MedicalAppointment(null, patient, specialist, dateAptm, timeAptm, true));
        return "Cita programada exitosamente para " + patient;
    }

    public String deleteAppointment(Long id) {
        for (MedicalAppointment appointment : repository.findAll()) {
            if (appointment.getId().equals(id)) {
                if (!appointment.isActive())
                    return "La cita ya estaba cancelada.";
                appointment.setActive(false);
                return "Cita ID " + id + " cancelada correctamente.";
            }
        }
        return "Error: No se encontró la cita con ID " + id;
    }
}
