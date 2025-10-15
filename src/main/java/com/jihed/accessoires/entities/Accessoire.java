package com.jihed.accessoires.entities;

import java.util.Date;

import jakarta.persistence.*;

@Entity
public class Accessoire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAccess;

    private String nomAccess;
    private String couleurAccess;
    private Double prixAccess;

    @Temporal(TemporalType.DATE)
    private Date dateSortieAccess;

    @ManyToOne
    private Marque marque;

    // ---- Getters and Setters ----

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
}
