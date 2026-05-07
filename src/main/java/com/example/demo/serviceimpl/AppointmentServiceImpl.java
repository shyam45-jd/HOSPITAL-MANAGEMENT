package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Appointment;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.service.AppontmentService;

import lombok.RequiredArgsConstructor;

@Service
public class AppointmentServiceImpl implements AppontmentService {
	@Autowired
	private AppointmentRepository appointmentRepository;

	@Override
	public Appointment saveAppointment(Appointment appointment) {
		return appointmentRepository.save(appointment);
	}

	@Override
	public List<Appointment> getAllAppointments() {
		return appointmentRepository.findAll();
	}

	@Override
	public Appointment getAppointmentById(Long id) {
		return appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));
	}

	@Override
	public Appointment updateAppointment(Long id, Appointment appointment) {

		Appointment existingAppointment = appointmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Appointment not found with id: " + id));

		existingAppointment.setDoctor(appointment.getDoctor());
		existingAppointment.setPatient(appointment.getPatient());

		return appointmentRepository.save(existingAppointment);
	}

	@Override
	public void deleteAppointment(Long id) {

		if (!appointmentRepository.existsById(id)) {
			throw new RuntimeException("Appointment not found with id: " + id);
		}

		appointmentRepository.deleteById(id);
	}
}
