package peaksoft.springboot.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.springboot.entity.Hospital;
import peaksoft.springboot.repo.HospitalRepository;
import peaksoft.springboot.service.HospitalService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;

    @Override
    public void save(Hospital hospital) {
        hospitalRepository.save(hospital);
    }

    @Override
    public List<Hospital> findAll() {
        return hospitalRepository.findAll();
    }

    @Override
    public Hospital findById(Long id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Hospital табылган жок: " + id));
    }

    @Override
    public void delete(Long id) {
        Hospital hospital = findById(id);
        hospitalRepository.delete(hospital);
    }

    @Override
    public Long countDoctors(Long hospitalId) {
        return hospitalRepository.countDoctorsByHospitalId(hospitalId);
    }

    @Override
    public Long countPatients(Long hospitalId) {
        return hospitalRepository.countPatientsByHospitalId(hospitalId);
    }


    }