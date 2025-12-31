package com.hosptial.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hosptial.Model.Appointment;
import com.hosptial.Model.Doctor;
import com.hosptial.Service.AppointmentService;

@RestController
@RequestMapping("appointments")
public class AppointmentController {
	
	
	@Autowired
	private AppointmentService appointmentService;
	
	@PostMapping("create/{doctorId}/{patientId}")
	public ResponseEntity<String>  createNewAppointment(@RequestBody Appointment appointment, @PathVariable int doctorId, @PathVariable int patientId) {
		
		try {
		      appointmentService.createNewAppointment(appointment, doctorId, patientId);
			return new ResponseEntity<>("Success", HttpStatus.CREATED);
		}
		catch(Exception e) {
			return new ResponseEntity("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@PutMapping("update/{appointmentId}/{doctorId}")
	public ResponseEntity<String> reAssignAppointmentToAnotherDoctor(@PathVariable int appointmentId, @PathVariable int doctorId){
		try {
			appointmentService.reAssignAppointmentToAnotherDoctor(appointmentId, doctorId);
			return new ResponseEntity<>("updated",HttpStatus.CREATED);
		}
		catch(Exception e) {
			return new ResponseEntity<>("Error"+e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	
	@RequestMapping("/getAll")
	public ResponseEntity<List<Appointment>> getAllAppointments() {
		try {
			
		List<Appointment> appointments = appointmentService.getAllAppointments();	
		
		return ResponseEntity.ok(appointments);
	}
	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
	}
}
}
