package com.example.demo.repository;
import com.example.demo.repository.DoctorRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

}
