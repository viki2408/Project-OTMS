package com.example.OTMS_Backend.AlertFilter.Controller;

import com.example.OTMS_Backend.AlertFilter.Service.AlertFilterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/AlertFilterController")
public class AlertFilterController {

    @Autowired
    public AlertFilterService service;

    @GetMapping("/getTotalCount")
    public ResponseEntity<?> totalCount()
    {
        return service.totalCount();
    }

    @GetMapping("/getOpenCount")
    public ResponseEntity<?> openCount()
    {
        return service.openAlert();
    }

    @GetMapping("/getCloseCount")
    public ResponseEntity<?> closeCount(){
        return service.closeAlert();
    }

    @GetMapping("/triggerAlertProcess")
    public ResponseEntity<?> triggerAlertProcess() {
        service.AlertProcess();
        return service.filter();
    }

    @GetMapping("/triggerAlertOpen")
    public ResponseEntity<?> triggerAlertOpen() {
        service.alertOpen();
        return service.filter();
    }

    @GetMapping("/triggerAlertClose")
    public ResponseEntity<?> triggerAlertClose() {
        service.alertClose();
        return service.filter();
    }
}
