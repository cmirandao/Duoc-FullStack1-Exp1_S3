package com.semana3.med_appointment.repositories;
import com.semana3.med_appointment.models.MedicalAppointment;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class MedicalRepository {
    private List<MedicalAppointment> appointments = new ArrayList<>();
    private Long currentId = 3L;

    public MedicalRepository() {
        // Registros iniciales
        appointments.add(new MedicalAppointment(1L, "Carlos Mendoza", "Cardiologia", "2026-04-06", "09:00", true));
        appointments.add(new MedicalAppointment(2L, "Elena Solis", "Pediatria", "2026-04-10", "10:30", true));
        appointments.add(new MedicalAppointment(3L, "Mario Hugo", "Traumatologia", "2026-04-11", "15:00", true));
    }

    public List<MedicalAppointment> findAll() {
        return appointments;
    }

    public void save(MedicalAppointment appointment) {
        // Auto Id, desde 4 en adelante
        currentId++;
        appointment.setId(currentId);
        appointments.add(appointment);
    }
}
