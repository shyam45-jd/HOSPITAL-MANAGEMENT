package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Doctor;
import com.example.demo.service.DoctorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {
	@Autowired
	private DoctorService service;

	@PostMapping
	public Doctor saveDoctor(@RequestBody Doctor doctor) {
		return service.saveDoctor(doctor);
	}

	@GetMapping
	public List<Doctor> getAllDoctors() {
		return service.getAllDoctors();
	}

	@GetMapping("/{id}")
	public Doctor getDoctorById(@PathVariable Long id) {
		return service.getDoctorById(id);
	}

	@PutMapping("/{id}")
	public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
		return service.updateDoctor(id, doctor);
	}

	@DeleteMapping("/{id}")
	public String deleteDoctor(@PathVariable Long id) {
		service.deleteDoctor(id);
		return "Doctor deleted successfully";
	}
}
