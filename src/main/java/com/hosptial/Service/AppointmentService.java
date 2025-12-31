package com.hosptial.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hosptial.Model.Appointment;
import com.hosptial.Model.Doctor;
import com.hosptial.Model.Patient;
import com.hosptial.Repository.AppointmentRepo;
import com.hosptial.Repository.DoctorRepo;
import com.hosptial.Repository.PatientRepo;

import lombok.RequiredArgsConstructor;

@Service

public class AppointmentService {

	@Autowired
	private AppointmentRepo appointmentRepo;
	@Autowired
	private DoctorRepo doctorRepo;
	@Autowired
	private PatientRepo patientRepo;

	public Appointment createNewAppointment(Appointment appointment, int doctorId, int patientId) {

		Doctor doctor = doctorRepo.findById(doctorId)
				.orElseThrow(() -> new RuntimeException("Doctor not found with id " + doctorId));

		Patient patient = patientRepo.findById(patientId)
				.orElseThrow(() -> new RuntimeException("Patient not found with id " + patientId));

		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		return appointmentRepo.save(appointment);

	}

	public Appointment reAssignAppointmentToAnotherDoctor(int appointmentId, int doctorId) {
		Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow();
		Doctor doctor = doctorRepo.findById(doctorId).orElseThrow();

		appointment.setDoctor(doctor);

		return appointment;
	}

	public List<Appointment> getAllAppointments() {

		return appointmentRepo.findAll();

	}

}
