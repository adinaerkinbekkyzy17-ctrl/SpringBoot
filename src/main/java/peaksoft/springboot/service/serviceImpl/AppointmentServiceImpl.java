package peaksoft.springboot.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot.entity.*;
import peaksoft.springboot.repo.*;
import peaksoft.springboot.service.AppointmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final HospitalRepository hospitalRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public void save(Appointment appointment,
                     Long hospitalId,
                     Long doctorId,
                     Long patientId,
                     Long departmentId) {

        appointment.setHospital(hospitalRepository.findById(hospitalId).orElseThrow());
        appointment.setDoctor(doctorRepository.findById(doctorId).orElseThrow());
        appointment.setPatient(patientRepository.findById(patientId).orElseThrow());
        appointment.setDepartment(departmentRepository.findById(departmentId).orElseThrow());

        appointmentRepository.save(appointment);
    }

    @Override
    public List<Appointment> findAll() {
        return appointmentRepository.findAllByOrderByDateDesc();
    }

    @Override
    public void delete(Long id) {
        appointmentRepository.deleteById(id);
    }
}