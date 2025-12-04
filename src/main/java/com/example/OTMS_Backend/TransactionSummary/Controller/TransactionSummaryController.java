package com.example.OTMS_Backend.TransactionSummary.Controller;

import com.example.OTMS_Backend.TransactionSummary.Entity.DataField;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import com.example.OTMS_Backend.TransactionSummary.Repository.DataFieldRepository;
import com.example.OTMS_Backend.TransactionSummary.Repository.TransactionSummaryRepository;
import com.example.OTMS_Backend.TransactionSummary.Service.TransactionSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import java.util.NoSuchElementException;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/TransactionSummaryController")
public class TransactionSummaryController {  // Corrected class name

//    private final TransactionSummaryService tsService;  // Corrected service reference
//
//    @Autowired
//    public TransactionSummaryController(TransactionSummaryService tsService) {  // Constructor-based injection
//        this.tsService = tsService;
//    }
//
//    @GetMapping("/getdata")
//    public List<TransactionSummaryEntity> getUsers() {
//        return tsService.getAllTransactions();  // Correct method call
//    }
//    @GetMapping("/pdf")
//    public ResponseEntity<byte[]> generateTransactionPdf() {
//        byte[] pdfBytes = tsService.generateTransactionReport();
//        return ResponseEntity.ok()
//                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transactionSummary.pdf")
//                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
//                .body(pdfBytes);
//
//    }
//    @GetMapping("/download-excel")
//    public ResponseEntity<byte[]> downloadExcelReport() {
//        byte[] excelData = tsService.generateExcelReport();
//
//        if (excelData.length == 0) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//        }
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.add("Content-Disposition", "attachment; filename=Transaction_Report.xlsx");
//        headers.add("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//
//        return ResponseEntity.ok()
//                .headers(headers)
//                .body(excelData);
//    }
//    @PostMapping("/updateStatus")
//    public ResponseEntity<String> updateStatus(@RequestBody Map<String, Long> load) {
//        Long ReferenceNumber = load.get("ReferenceNumber");
//        if (ReferenceNumber!= null) {
//            try {
//                boolean updated = tsService.updateTransactionStatusToProcessing(ReferenceNumber);
//                if (updated) {
//                    return ResponseEntity.ok("Status updated");
//                } else {
//                    return ResponseEntity.ok("Status not updated. Because either it is not '-', or reference number does not exist.");
//                }
//
//            } catch (Exception e) {
//                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                        .body("Error updating status: " + e.getMessage());
//            }
//        } else {
//            return ResponseEntity.badRequest().body("Reference number not provided.");
//        }
//    }

    //vignesh
    private final TransactionSummaryService tsService;  // Corrected service reference

    @Autowired
    public TransactionSummaryController(TransactionSummaryService tsService) {  // Constructor-based injection
        this.tsService = tsService;
    }

    @GetMapping("/getdata")
    public List<TransactionSummaryEntity> getUsers() {
        return tsService.getAllTransactions();  // Correct method call
    }
    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generateTransactionPdf() {
        byte[] pdfBytes = tsService.generateTransactionReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transactionSummary.pdf")
                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                .body(pdfBytes);

    }
    @GetMapping("/download-excel")
    public ResponseEntity<byte[]> downloadExcelReport() {
        byte[] excelData = tsService.generateExcelReport();

        if (excelData.length == 0) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=Transaction_Report.xlsx");
        headers.add("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

        return ResponseEntity.ok()
                .headers(headers)
                .body(excelData);
    }
    @PostMapping("/updateStatus")
    public ResponseEntity<String> updateStatus(@RequestBody Map<String, Long> load) {
        Long ReferenceNumber = load.get("ReferenceNumber");
        if (ReferenceNumber!= null) {
            try {
                boolean updated = tsService.updateTransactionStatusToProcessing(ReferenceNumber);
                if (updated) {
                    return ResponseEntity.ok("Status updated");
                } else {
                    return ResponseEntity.ok("Status not updated. Because either it is not '-', or reference number does not exist.");
                }

            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("Error updating status: " + e.getMessage());
            }
        } else {
            return ResponseEntity.badRequest().body("Reference number not provided.");
        }
    }
//    @RequestMapping("/api")
//    public class TransactionController {

    @Autowired
    private DataFieldRepository dataFieldRepo;

    @Autowired
    private TransactionSummaryRepository summaryRepo;

    // GET all from data_field
    @GetMapping("/datafield")
    public List<DataField> getAllDataField() {
        return dataFieldRepo.findAll();
    }
    //   }
    @PostMapping("/transfer/{referenceNumber}")
    public ResponseEntity<String> transferData(@PathVariable Long referenceNumber) {
        try {
            String message = tsService.transferData(referenceNumber);
            return ResponseEntity.ok(message);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e) {
            e.printStackTrace(); // 👈 Add this
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @PostMapping("/transfer/batch")
    public ResponseEntity<String> transferMultiple(@RequestBody List<Long> referenceNumbers) {
        try {
            String result = tsService.transferMultiple(referenceNumbers);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}