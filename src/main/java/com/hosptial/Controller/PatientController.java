package com.hosptial.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.hosptial.HospitalManagementSystemApplication;
import com.hosptial.Model.Patient;
import com.hosptial.Service.PatientService;

@RestController
@RequestMapping("Patient")
public class PatientController {

    private final HospitalManagementSystemApplication hospitalManagementSystemApplication;

	
	@Autowired
	private PatientService patientService;

    PatientController(HospitalManagementSystemApplication hospitalManagementSystemApplication) {
        this.hospitalManagementSystemApplication = hospitalManagementSystemApplication;
    }
	
    @GetMapping("/getAll")
    public ResponseEntity<List<Patient>> getAllPatient() {
        try {
            List<Patient> patients = patientService.getAllPatient();
            return ResponseEntity.ok(patients);   // 200 OK
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


	 @PostMapping("/addPatient")
	 public ResponseEntity<String> addPatient(@RequestBody Patient patient) {
		
		 try {
			 patientService.addPatient(patient);
		 return new ResponseEntity<>("Patient Added",HttpStatus.ACCEPTED);
	 }
		 catch(Exception e) {
			 return new ResponseEntity<>("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		 }
			 
		 }
	 
	 @GetMapping("/{id}")
	 public ResponseEntity<Patient> PatientById(@PathVariable int id) {
		 try {
		 Patient patient = patientService.getById(id);
		 return ResponseEntity.ok(patient);
		 
	 }
		 catch(Exception e) {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		 }
}
	 
	 @DeleteMapping("/{id}")
	 public ResponseEntity<String> deletePatientRecord(@PathVariable int id) {
		 
		 try {
		 patientService.deleteById(id);
		 return new ResponseEntity<>("Deleted",HttpStatus.OK);
	 }
		 catch(Exception e) {
			 return new ResponseEntity<>("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		 }
		 
}
}