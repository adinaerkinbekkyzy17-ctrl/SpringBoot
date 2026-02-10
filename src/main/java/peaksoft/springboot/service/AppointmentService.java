package peaksoft.springboot.service;

import peaksoft.springboot.entity.Appointment;

import java.util.List;

public interface AppointmentService {
    void save(Appointment appointment,
              Long hospitalId,
              Long doctorId,
              Long patientId,
              Long departmentId);

    List<Appointment> findAll();

    void delete(Long id);
}
