package peaksoft.springboot.service;

import peaksoft.springboot.entity.Patient;

import java.util.List;

public interface PatientService {

    void save(Patient patient, Long hospitalId);

    List<Patient> findAll();

    void delete(Long id);
}