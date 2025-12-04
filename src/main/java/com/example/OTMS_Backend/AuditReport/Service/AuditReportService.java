package com.example.OTMS_Backend.AuditReport.Service;
import com.example.OTMS_Backend.AuditReport.Entity.AuditReportEntity;
import com.example.OTMS_Backend.AuditReport.Repository.AuditReportRepository;
import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Login.Repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
@Service
public class AuditReportService {
    @Autowired
    private LoginRepository repository;

    @Autowired
    private AuditReportRepository auditRepository;

    public List<AuditReportEntity> createAudit(String username) {
        // Fetch user from database
        LoginEntity user = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Format time in 12-hour format with AM/PM
        //DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");  // 12-hour format
        //String formattedTime = LocalTime.now().format(timeFormatter);

        // Create audit log entry
        AuditReportEntity audit = new AuditReportEntity();
        audit.setUser(user);
        audit.setUsername(user.getUsername());
        audit.setUser_role(user.getUser_role());
        audit.setBranch_code(user.getBranch_code());
        audit.setLogin_date(LocalDate.now());
        audit.setLogin_time(LocalTime.now());
        audit.setIp_address(getLocalhostIP());

        // Save and return updated logs
        auditRepository.save(audit);
        return auditRepository.findAllOrdered();
    }
    public List<AuditReportEntity> getAllAuditsOrdered() {
        return auditRepository.findAllOrdered(); // for non-paginated view
    }

    private String getLocalhostIP() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            return "127.0.0.1";
        }
    }
    public Page<AuditReportEntity> getPagedAudits(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return auditRepository.findAllOrderedPaged(pageable);
    }

    public long getLoginCount(String username) {
        return auditRepository.countByUsername(username);
    }

    public ResponseEntity<?> getAllAuditRecords() {
        return new ResponseEntity<>(auditRepository.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<?> getAllUsernames() {
        return new ResponseEntity<>(auditRepository.findAllUsernames(), HttpStatus.OK);
    }
}
