package org.example.session13_bai5.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "patient_code")
    private String patientCode;

    @OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();

    public Prescription() {
    }

    public Prescription(String patientCode) {
        this.patientCode = patientCode;
    }

    public void addDetail(PrescriptionDetail detail) {
        details.add(detail);
        detail.setPrescription(this);
    }

    public Long getId() {
        return id;
    }

    public String getPatientCode() {
        return patientCode;
    }

    public List<PrescriptionDetail> getDetails() {
        return details;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPatientCode(String patientCode) {
        this.patientCode = patientCode;
    }

    public void setDetails(List<PrescriptionDetail> details) {
        this.details.clear();
        if (details != null) {
            for (PrescriptionDetail detail : details) {
                addDetail(detail);
            }
        }
    }
}