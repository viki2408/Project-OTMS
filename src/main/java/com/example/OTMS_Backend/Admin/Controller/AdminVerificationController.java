package com.example.OTMS_Backend.Admin.Controller;

import com.example.OTMS_Backend.Admin.Service.AdminVerficationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/AdminVerification")
public class AdminVerificationController {
    @Autowired
    AdminVerficationService adminVerficationService;

    @PostMapping("/verify/{accountNumber}")
    public ResponseEntity<String> verifyAccount(@PathVariable Long accountNumber) {
        adminVerficationService.verifyAccount(accountNumber);
        return ResponseEntity.ok("Account verified successfully");
    }

    @PostMapping("/not-verify/{accountNumber}")
    public ResponseEntity<String> notVerifyAccount(@PathVariable Long accountNumber) {
        adminVerficationService.notVerifyAccount(accountNumber);
        return ResponseEntity.ok("Account verification failed");
    }
}
