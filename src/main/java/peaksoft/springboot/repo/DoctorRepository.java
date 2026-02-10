package peaksoft.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.springboot.entity.Doctor;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    boolean existsByEmail(String email);

    List<Doctor> findAllByHospitalId(Long hospitalId);
}