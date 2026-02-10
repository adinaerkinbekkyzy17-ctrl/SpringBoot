package peaksoft.springboot.service;

import peaksoft.springboot.entity.Hospital;

import java.util.List;

public interface HospitalService {


    void save(Hospital hospital);

    List<Hospital> findAll();

    Hospital findById(Long id);

    void delete(Long id);

    Long countDoctors(Long hospitalId);

    Long countPatients(Long hospitalId);


}