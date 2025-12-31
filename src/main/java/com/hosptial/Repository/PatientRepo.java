package com.hosptial.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hosptial.Model.Patient;

public interface PatientRepo extends JpaRepository<Patient,Integer > {

}
