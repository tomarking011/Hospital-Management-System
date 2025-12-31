package com.hosptial.Controller;

import java.util.List;

import org.hibernate.service.spi.InjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hosptial.Model.Insurance;
import com.hosptial.Service.InsuranceService;

@RestController
@RequestMapping("insurance")
public class InsuranceController {
           
	
	   @Autowired
       private InsuranceService insuranceService ;
	   
	   @PostMapping("/assign/{patientId}")
	   public ResponseEntity<String> assignInsuranceToPatient(@RequestBody Insurance insurance, @PathVariable int patientId) {
		   
		   try {
			   insuranceService.assignInsuranceToPatient(insurance, patientId);
			   return new ResponseEntity<>("Assigned",HttpStatus.ACCEPTED);
			   
		   }
		   catch(Exception e) {
			   return new ResponseEntity<>("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		   }
	   }
	   
	   @PostMapping("/create")
	   public ResponseEntity<String>CreateInsurance(@RequestBody Insurance insurance) {
		   
		   try {
		   insuranceService.addInsurance(insurance);
		   return new  ResponseEntity<>("Insurance Created",HttpStatus.CREATED);
	   }
		   catch(Exception e) {
			   return new ResponseEntity<>("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		   }
}        
	   
	   @GetMapping("/allInsurances")
	   public ResponseEntity<List<Insurance>> GetAllInsurances() {
		   try {
		  List<Insurance> insurances= insuranceService.getAllInsurances();
		  return ResponseEntity.ok(insurances);
	   }
		   catch(Exception e) {
			   return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		   }
}
}
