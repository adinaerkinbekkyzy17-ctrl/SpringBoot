package peaksoft.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.springboot.entity.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    Long countDoctorsByHospitalId(Long hospitalId);

    Long countPatientsByHospitalId(Long hospitalId);
}