package com.example.OTMS_Backend.AlertSystem.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/AlertSystemController")
public class AlertSystemController {

    @PostMapping("/uploadImage/{username}")
    public ResponseEntity<String> uploadProfileImage(@PathVariable String username, @RequestParam("image") MultipartFile file) {
        String response = service.uploadProfileImage(username, file);
        return ResponseEntity.ok(response);
    }
}
