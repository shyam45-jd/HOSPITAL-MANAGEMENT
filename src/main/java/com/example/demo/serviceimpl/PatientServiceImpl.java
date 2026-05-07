package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Patient;
import com.example.demo.repository.PatientRepository;
import com.example.demo.service.PatientService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
	@Autowired
	private PatientRepository patientRepository;

	@Override
	public Patient savePatient(Patient patient) {
		return patientRepository.save(patient);
	}

	@Override
	public List<Patient> getAllPatients() {
		return patientRepository.findAll();
	}

	@Override
	public Patient getPatientById(Long id) {
		return patientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
	}

	@Override
	public Patient updatePatient(Long id, Patient patient) {

		Patient existingPatient = patientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

		existingPatient.setName(patient.getName());
		existingPatient.setAge(patient.getAge());

		return patientRepository.save(existingPatient);
	}

	@Override
	public void deletePatient(Long id) {

		if (!patientRepository.existsById(id)) {
			throw new RuntimeException("Patient not found with id: " + id);
		}

		patientRepository.deleteById(id);
	}
}
