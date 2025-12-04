package com.example.OTMS_Backend.Admin.Service;

import com.example.OTMS_Backend.Admin.Entity.AdminEntity;
import com.example.OTMS_Backend.Admin.Repository.AdminRepository;
import com.example.OTMS_Backend.Admin.Repository.AlertSystemRepository;
import com.example.OTMS_Backend.Admin.Requests.AdminReviewResponse;
import com.example.OTMS_Backend.AlertSystem.Entity.AlertSystemEntity;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminReviewPageService {
    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private AlertSystemRepository alertSystemRepository;

    @Transactional
    public AdminReviewResponse getReviewPageData(Long accountNumber) {
        AdminEntity admin = adminRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        AlertSystemEntity alertSystem  = alertSystemRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Create a response object to send back to the frontend
        AdminReviewResponse response = new AdminReviewResponse();
        response.setAccountHolderName(admin.getAccountHolderName());
        response.setAccountStatus(admin.getAccountStatus().toString());
        response.setVerificationStatus(admin.getVerificationStatus().toString());
        response.setPanCardImage(alertSystem.getProof()); // Assuming the PAN image is stored in the entity

        return response;
    }
}
