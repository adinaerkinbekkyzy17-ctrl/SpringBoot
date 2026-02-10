package peaksoft.springboot.repo;

public interface HospitalRepositoryCustom {

    Long countDoctorsByHospitalId(Long hospitalId);

    Long countPatientsByHospitalId(Long hospitalId);
}
