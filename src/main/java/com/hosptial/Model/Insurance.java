package com.hosptial.Model;

import java.sql.Date;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Insurance {
	
	@Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
	
	private String policyNumber;
	private String provider;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date validUntil;
	private LocalDateTime createdAt; 
	
	
	@OneToOne(mappedBy="insurance")
	@JsonBackReference
	private Patient patient;


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getPolicyNumber() {
		return policyNumber;
	}


	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}


	public String getProvider() {
		return provider;
	}


	public void setProvider(String provider) {
		this.provider = provider;
	}


	public Date getValidUntil() {
		return validUntil;
	}


	public void setValidUntil(Date validUntil) {
		this.validUntil = validUntil;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	public Patient getPatient() {
		return patient;
	}


	public void setPatient(Patient patient) {
		this.patient = patient;
	}


	public Insurance(int id, String policyNumber, String provider, Date validUntil, LocalDateTime createdAt,
			Patient patient) {
		super();
		this.id = id;
		this.policyNumber = policyNumber;
		this.provider = provider;
		this.validUntil = validUntil;
		this.createdAt = createdAt;
		this.patient = patient;
	}


	@Override
	public String toString() {
		return "Insurance [id=" + id + ", policyNumber=" + policyNumber + ", provider=" + provider + ", validUntil="
				+ validUntil + ", createdAt=" + createdAt + ", patient=" + patient + "]";
	}


	public Insurance() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
}
