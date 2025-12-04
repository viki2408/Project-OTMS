package com.example.OTMS_Backend.AlertSystem.Service;

import com.example.OTMS_Backend.AlertSystem.Repository.AlertSystemRepository1;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class AlertSystemService {
    @Autowired
    private AlertSystemRepository1 alertSystemRepository;
    @PersistenceContext
    private EntityManager entityManager;

    public List<Map<String, Object>> getAllAlerts() {
        return alertSystemRepository.getAlertsData().stream().map(obj -> {
            Map<String, Object> map = new HashMap<>();
            map.put("accountNumber", obj[0]);
            map.put("referenceNumber", obj[1]);
            map.put("userName", obj[2]);
            map.put("approvalStatus", obj[3]);
            return map;
        }).collect(Collectors.toList());
    }


    public TransactionSummaryEntity getTransaction(Long referenceNumber) {
        return alertSystemRepository.findByReferenceNumber(referenceNumber);
    }
    @Transactional
    public String uploadProofImage(Long referenceNumber, MultipartFile file) {
        try {
            // Convert MultipartFile to byte array
            byte[] imageBytes = file.getBytes();

            // Update the proof in the database
            int updated = entityManager.createNativeQuery(
                            "UPDATE alert_system SET proof = ? WHERE Reference_Number = ?")
                    .setParameter(1, imageBytes)
                    .setParameter(2, referenceNumber)
                    .executeUpdate();

            if (updated > 0) {
                return  "Image uploaded successfully!";
            } else {
                return "Username not found!";
            }

        } catch (IOException e) {
            return "Failed to upload image: " + e.getMessage();
        }
    }
}
