package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Patient;
import com.example.demo.service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

	private final PatientService service;

	public PatientController(PatientService service) {
		this.service = service;
	}

	@PostMapping
	public Patient savePatient(@RequestBody Patient patient) {
		return service.savePatient(patient);
	}

	@GetMapping
	public List<Patient> getAllPatients() {
		return service.getAllPatients();
	}

	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable Long id) {
		return service.getPatientById(id);
	}

	@PutMapping("/{id}")
	public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
		return service.updatePatient(id, patient);
	}

	@DeleteMapping("/{id}")
	public String deletePatient(@PathVariable Long id) {
		service.deletePatient(id);
		return "Patient deleted successfully";
	}
}
