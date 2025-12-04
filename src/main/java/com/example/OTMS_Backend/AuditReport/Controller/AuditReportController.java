package com.example.OTMS_Backend.AuditReport.Controller;

import com.example.OTMS_Backend.AuditReport.Entity.AuditReportEntity;
import com.example.OTMS_Backend.AuditReport.Service.AuditReportService;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("AuditReportController")
@CrossOrigin(origins = "http://localhost:4200")
public class AuditReportController {
    @Autowired
    private AuditReportService auditService;

    @PostMapping("/store")
    public List<AuditReportEntity> storeAudit(@RequestParam String username) {
        return auditService.createAudit(username);
    }

    @GetMapping("/logs")
    public List<AuditReportEntity> getAuditLogs() {
        return auditService.getAllAuditsOrdered();
    }

    @GetMapping("/logs/paged")
    public Page<AuditReportEntity> getAuditLogsPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return auditService.getPagedAudits(page, size);
    }

    @GetMapping("/login-count")
    public ResponseEntity<JSONObject> getLoginCount(@RequestParam String userName) {
        long count = auditService.getLoginCount(userName);
        JSONObject obj = new JSONObject();
        obj.put("count", count);
        return new ResponseEntity<>(obj, HttpStatus.OK);
    }

    @GetMapping("/datafetch")
    public ResponseEntity<?> getAllAuditRecords() {
        return auditService.getAllAuditRecords();
    }

    @GetMapping("/AllUsernames")
    public ResponseEntity<?> getAllUsernames() {
        return auditService.getAllUsernames();
    }
}
