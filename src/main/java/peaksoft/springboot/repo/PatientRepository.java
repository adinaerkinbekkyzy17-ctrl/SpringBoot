package peaksoft.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.springboot.entity.Patient;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findAllByHospitalId(Long hospitalId);
}