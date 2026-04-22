package org.example.session13_bai5.service;

import org.example.session13_bai5.dto.PrescriptionDetailForm;
import org.example.session13_bai5.dto.PrescriptionForm;
import org.example.session13_bai5.entity.Medicine;
import org.example.session13_bai5.entity.Prescription;
import org.example.session13_bai5.entity.PrescriptionDetail;
import org.example.session13_bai5.repository.MedicineRepository;
import org.example.session13_bai5.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final MedicineRepository medicineRepository;

    public PrescriptionService(PrescriptionRepository prescriptionRepository, MedicineRepository medicineRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.medicineRepository = medicineRepository;
    }

    public List<Prescription> findAll(String patientCode) {
        if (patientCode == null || patientCode.trim().isEmpty()) {
            return prescriptionRepository.findAll();
        }
        return prescriptionRepository.findByPatientCode(patientCode.trim());
    }

    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    public String savePrescription(PrescriptionForm form) {
        if (form.getPatientCode() == null || form.getPatientCode().trim().isEmpty()) {
            return "Mã bệnh nhân không được để trống.";
        }

        boolean hasValidDetail = false;

        Prescription prescription = new Prescription();
        prescription.setPatientCode(form.getPatientCode().trim());

        if (form.getDetails() != null) {
            for (PrescriptionDetailForm detailForm : form.getDetails()) {
                if (detailForm.getMedicineId() == null) {
                    continue;
                }

                if (detailForm.getQuantity() == null) {
                    return "Số lượng thuốc không được để trống.";
                }

                if (detailForm.getQuantity() < 0) {
                    return "Số lượng thuốc không được âm.";
                }

                Medicine medicine = medicineRepository.findById(detailForm.getMedicineId());
                if (medicine == null) {
                    return "Thuốc được chọn không tồn tại.";
                }

                PrescriptionDetail detail = new PrescriptionDetail();
                detail.setMedicine(medicine);
                detail.setQuantity(detailForm.getQuantity());

                prescription.addDetail(detail);
                hasValidDetail = true;
            }
        }

        if (!hasValidDetail) {
            return "Đơn thuốc phải có ít nhất 1 dòng thuốc.";
        }

        prescriptionRepository.save(prescription);
        return null;
    }
}