package com.example.OTMS_Backend.AlertSystem.Controller;
import com.example.OTMS_Backend.AlertSystem.Service.AlertSystemService;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/AlertSystemController")
@CrossOrigin(origins = "http://localhost:4200")
public class AlertSystemController {
    @Autowired
    private AlertSystemService alertSystemService;

    @GetMapping("/data")
    public ResponseEntity<List<Map<String, Object>>> getAlerts() {
        return ResponseEntity.ok(alertSystemService.getAllAlerts());
    }

    @GetMapping("/trans/{referenceNumber}")
    public ResponseEntity<TransactionSummaryEntity> getTransaction(@PathVariable Long referenceNumber) {
        return ResponseEntity.ok(alertSystemService.getTransaction(referenceNumber));
    }
    @PostMapping("/uploadProof/{referenceNumber}")
    public ResponseEntity<String> uploadProof(@PathVariable Long referenceNumber , @RequestParam("image") MultipartFile file) {
        String response = alertSystemService.uploadProofImage(referenceNumber, file);
        return ResponseEntity.ok(response);
    }

}
