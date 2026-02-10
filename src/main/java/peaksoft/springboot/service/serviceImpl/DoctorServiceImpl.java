package peaksoft.springboot.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot.entity.Department;
import peaksoft.springboot.entity.Doctor;
import peaksoft.springboot.entity.Hospital;
import peaksoft.springboot.repo.DepartmentRepository;
import peaksoft.springboot.repo.DoctorRepository;
import peaksoft.springboot.repo.HospitalRepository;
import peaksoft.springboot.service.DoctorService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;
    private final HospitalRepository hospitalRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public void save(Doctor doctor, Long hospitalId, Long departmentId) {

        Hospital hospital = hospitalRepository.findById(hospitalId)
                .orElseThrow(() ->
                        new RuntimeException("Hospital not found: " + hospitalId));

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new RuntimeException("Department not found: " + departmentId));

        doctor.setHospital(hospital);
        doctor.setDepartment(department);

        doctorRepository.save(doctor);
    }

    @Override
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor findById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found: " + id));
    }

    @Override
    public void delete(Long id) {
        doctorRepository.deleteById(id);
    }
}
