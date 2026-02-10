package peaksoft.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.springboot.entity.Appointment;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findAllByOrderByDateDesc();

    List<Appointment> findAllByHospitalId(Long hospitalId);
}