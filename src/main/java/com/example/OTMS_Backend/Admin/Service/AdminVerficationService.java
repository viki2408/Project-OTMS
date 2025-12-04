package com.example.OTMS_Backend.Admin.Service;

import com.example.OTMS_Backend.Admin.Entity.AdminEntity;
import com.example.OTMS_Backend.Admin.Repository.AdminRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminVerficationService {
    @Autowired
    private AdminRepository adminRepository;

    @Transactional
    public void verifyAccount(Long accountNumber) {
        AdminEntity admin = adminRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        admin.setVerificationStatus(AdminEntity.VerificationStatus.DONE);
        admin.setPanVerificationStatus(AdminEntity.PanVerificationStatus.Verified);

        adminRepository.save(admin);
    }

    @Transactional
    public void notVerifyAccount(Long accountNumber) {
        AdminEntity admin = adminRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        admin.setVerificationStatus(AdminEntity.VerificationStatus.FAILED);
        admin.setPanVerificationStatus(AdminEntity.PanVerificationStatus. UnVerified);

        adminRepository.save(admin);
    }
}
