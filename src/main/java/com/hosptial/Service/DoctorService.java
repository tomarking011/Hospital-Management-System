package com.hosptial.Service;

import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hosptial.Model.Department;
import com.hosptial.Model.Doctor;
import com.hosptial.Repository.DoctorRepo;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepo doctorRepo;

    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public void CreateDoctor(Doctor doctor) {
        if (doctor.getDepartments() != null) {
            for (Department d : doctor.getDepartments()) {
                if (d.getDoctors() == null) {
                    d.setDoctors(new HashSet<>()); // initialize if null
                }
                d.getDoctors().add(doctor); // add the doctor to the department
            }
        }
        doctorRepo.save(doctor);
    }
}
