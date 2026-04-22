package org.example.session13_bai5.dto;

import java.util.ArrayList;
import java.util.List;

public class PrescriptionForm {

    private String patientCode;
    private List<PrescriptionDetailForm> details = new ArrayList<>();

    public PrescriptionForm() {
    }

    public String getPatientCode() {
        return patientCode;
    }

    public List<PrescriptionDetailForm> getDetails() {
        return details;
    }

    public void setPatientCode(String patientCode) {
        this.patientCode = patientCode;
    }

    public void setDetails(List<PrescriptionDetailForm> details) {
        this.details = details;
    }
}