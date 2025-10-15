package com.jihed.accessoires.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Marque {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idMar; 
	
	private String nomMar; 
	private String paysMar;
	
	@OneToMany(mappedBy = "marque") 
	@JsonIgnore
	private List<Accessoire> accessoires;
	
	@Version
	private int version;

	public Long getIdMar() {
		return idMar;
	}

	public void setIdMar(Long idMar) {
		this.idMar = idMar;
	}

	public String getNomMar() {
		return nomMar;
	}

	public void setNomMar(String nomMar) {
		this.nomMar = nomMar;
	}

	public String getPaysMar() {
		return paysMar;
	}

	public void setPaysMar(String paysMar) {
		this.paysMar = paysMar;
	}

	public List<Accessoire> getAccessoires() {
		return accessoires;
	}

	public void setAccessoires(List<Accessoire> accessoires) {
		this.accessoires = accessoires;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	} 
	
	}
	 
	 
	