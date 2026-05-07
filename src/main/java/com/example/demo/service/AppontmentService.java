package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Appointment;

public interface AppontmentService {
	
	Appointment saveAppointment(Appointment appointment);

	List<Appointment> getAllAppointments();

	Appointment getAppointmentById(Long id);

	Appointment updateAppointment(Long id, Appointment appointment);

	void deleteAppointment(Long id);

}
