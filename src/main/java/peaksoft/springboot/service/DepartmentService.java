package peaksoft.springboot.service;

import peaksoft.springboot.entity.Department;

import java.util.List;

public interface DepartmentService {

    void save(Department department);

    List<Department> findAll();

    Department findById(Long id);

    void delete(Long id);


}