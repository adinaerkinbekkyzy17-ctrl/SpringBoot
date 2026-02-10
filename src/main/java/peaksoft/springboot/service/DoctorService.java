package peaksoft.springboot.service;

import peaksoft.springboot.entity.Doctor;

import java.util.List;

public interface DoctorService {

    void save(Doctor doctor, Long hospitalId, Long departmentId);

    List<Doctor> findAll();

    Doctor findById(Long id);

    void delete(Long id);

}