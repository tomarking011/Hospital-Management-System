package com.hosptial.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hosptial.Model.Insurance;
import com.hosptial.Model.Patient;
import com.hosptial.Repository.InsuranceRepo;
import com.hosptial.Repository.PatientRepo;

import lombok.RequiredArgsConstructor;

@Service

public class InsuranceService {
    
	
	@Autowired
	private InsuranceRepo insuranceRepo; 
	@Autowired
	private PatientRepo patientRepo;
	
	public Patient assignInsuranceToPatient(Insurance insurance, int patientId){
		
		
		Patient patient= patientRepo.findById(patientId).orElseThrow();
		
	     patient.setInsurance(insurance);
	     insurance.setPatient(patient);

		
		return patient;
	}
	
	public Patient removePatientInsurance(int patientId) {
		Patient patient = patientRepo.findById(patientId).orElseThrow();
		
		patient.setInsurance(null);
		return patient;
	}

	public void addInsurance(Insurance insurance) {
		insuranceRepo.save(insurance);
		
		
	}

	public List<Insurance> getAllInsurances() {
		
		return insuranceRepo.findAll();
		
		
	}

	
}
