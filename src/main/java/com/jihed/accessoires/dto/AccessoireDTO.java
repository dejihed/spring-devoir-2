package com.jihed.accessoires.dto;

import java.util.Date;

import com.jihed.accessoires.entities.Marque;


public class AccessoireDTO {
	private Long idAccess;
	private String nomAccess;
	private String couleurAccess;
	private Double prixAccess;
	private Date dateSortieAccess;
	private Marque marque;
	private String nomMar;
	public Long getIdAccess() {
		return idAccess;
	}
	public void setIdAccess(Long idAccess) {
		this.idAccess = idAccess;
	}
	public String getNomAccess() {
		return nomAccess;
	}
	public void setNomAccess(String nomAccess) {
		this.nomAccess = nomAccess;
	}
	public String getCouleurAccess() {
		return couleurAccess;
	}
	public void setCouleurAccess(String couleurAccess) {
		this.couleurAccess = couleurAccess;
	}
	public Double getPrixAccess() {
		return prixAccess;
	}
	public void setPrixAccess(Double prixAccess) {
		this.prixAccess = prixAccess;
	}
	public Date getDateSortieAccess() {
		return dateSortieAccess;
	}
	public void setDateSortieAccess(Date dateSortieAccess) {
		this.dateSortieAccess = dateSortieAccess;
	}
	public Marque getMarque() {
		return marque;
	}
	public void setMarque(Marque marque) {
		this.marque = marque;
	}
	public String getNomMar() {
		return nomMar;
	}
	public void setNomMar(String nomMar) {
		this.nomMar = nomMar;
	}
}