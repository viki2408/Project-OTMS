package com.example.OTMS_Backend.Dashboard.Controller;

import com.example.OTMS_Backend.Dashboard.Entity.DashboardEntity;
import com.example.OTMS_Backend.Dashboard.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/DashboardController")
public class DashboardController {
    @Autowired
    public DashboardService service;

    @GetMapping("/transactionCount")
    public ResponseEntity<?> TransactionCount()
    {
        return service.countTransaction();
    }

    @GetMapping("/branchCount")
    public ResponseEntity<?> branchCount() {
        return service.countBranch();
    }

    @GetMapping("/allData")
    public ResponseEntity<List<DashboardEntity>> getAllData() {
        List<DashboardEntity> data = service.getAllData();
        return new ResponseEntity<>(data, HttpStatus.OK);
    }


//    @GetMapping("/reference/{referenceNumber}")
//    public ResponseEntity<DashboardEntity> getTransactionByReferenceNumber(
//            @PathVariable BigInteger referenceNumber) {
//
//        Optional<DashboardEntity> transaction = service.getTransactionByReferenceNumber(referenceNumber);
//
//        if (transaction.isPresent()) {
//            return new ResponseEntity<>(transaction.get(), HttpStatus.OK);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }

    // OTMS_Controller.java
    @GetMapping("/pagination")
    public ResponseEntity<Page<DashboardEntity>> paging(
            @RequestParam(value = "searchscope", defaultValue = "0") int searchscope,
            @RequestParam("page") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        try {
            Page<DashboardEntity> data = service.paging( page, size);
            return new ResponseEntity<>(data, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generateTransactionPdf() {
        byte[] pdfBytes = service.generateTransactionReport();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=transactions.pdf")
                .header(HttpHeaders.CONTENT_TYPE, "application/pdf")
                .body(pdfBytes);
    }

    //Transaction alert count
    @GetMapping("transactionAlert")
    public ResponseEntity<?> TranscationAlert(){
        return service.countAlert();
    }

    //email
    @GetMapping("/email")
    public ResponseEntity<?> demo7(@RequestParam String email1, @RequestParam String email2) {
        return service.mail(email1, email2);
    }
}