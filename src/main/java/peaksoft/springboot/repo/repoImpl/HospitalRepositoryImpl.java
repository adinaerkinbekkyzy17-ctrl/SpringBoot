package peaksoft.springboot.repo.repoImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import peaksoft.springboot.repo.HospitalRepositoryCustom;

@Repository
public class HospitalRepositoryImpl implements HospitalRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Long countDoctorsByHospitalId(Long hospitalId) {
        return entityManager.createQuery(
                        "select count(d) from Doctor d where d.hospital.id = :id",
                        Long.class
                ).setParameter("id", hospitalId)
                .getSingleResult();
    }

    @Override
    public Long countPatientsByHospitalId(Long hospitalId) {
        return entityManager.createQuery(
                        "select count(p) from Patient p where p.hospital.id = :id",
                        Long.class
                ).setParameter("id", hospitalId)
                .getSingleResult();
    }
}