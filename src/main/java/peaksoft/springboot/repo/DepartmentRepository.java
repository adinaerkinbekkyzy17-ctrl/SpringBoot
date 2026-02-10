package peaksoft.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import peaksoft.springboot.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByNameAndHospitalId(String name, Long hospitalId);
}