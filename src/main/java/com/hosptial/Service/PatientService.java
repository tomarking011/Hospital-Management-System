package com.hosptial.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hosptial.Model.Appointment;
import com.hosptial.Model.Patient;
import com.hosptial.Repository.PatientRepo;

@Service
public class PatientService {
     
	
	@Autowired
    private  PatientRepo patientRepo;

   
    public List<Patient> getAllPatient() {
        return patientRepo.findAll();
    }

    public Patient addPatient(Patient patient) {
        if (patient.getAppointments() != null) {
            for (Appointment a : patient.getAppointments()) {
                a.setPatient(patient);
            }
        }
       
        return patientRepo.save(patient);
    }

    public Patient getById(Integer id) {
        return patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + id));
    }

    public void deleteById(Integer id) {
        patientRepo.deleteById(id);
    }
}
