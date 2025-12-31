package com.hosptial.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hosptial.Model.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment,Integer> {

}
