package org.example.session13_bai5.dto;

public class PrescriptionDetailForm {

    private Long medicineId;
    private Integer quantity;

    public PrescriptionDetailForm() {
    }

    public Long getMedicineId() {
        return medicineId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setMedicineId(Long medicineId) {
        this.medicineId = medicineId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}