package com.hosptial.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hosptial.Model.Department;

public interface DepartmentRepo extends JpaRepository<Department,Integer> {

}
