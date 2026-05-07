package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

	@Entity   // 🔥 THIS IS IMPORTANT
	@Table(name = "doctors")
	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	public class Doctor {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)   
	    private Long id;

	    private String name;
	    public String getName() {
			return name;
		}
		public void setNa1me(String name) {
			this.name = name;
		}
		public String getSpecialization() {
			return specialization;
		}
		public void setSpecialization(String specialization) {
			this.specialization = specialization;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		private String specialization;
	    private String phone;
	}


