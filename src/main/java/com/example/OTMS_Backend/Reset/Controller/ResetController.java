package com.example.OTMS_Backend.Reset.Controller;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Reset.Service.ResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/ResetController")
public class ResetController {

    @Autowired
    private ResetService service;
    @PutMapping("/resetpass")
    public ResponseEntity<?> reset(@RequestParam String username,
                                   @RequestBody LoginEntity otms_login){
        return service.resetpass(username,otms_login);
    }
}
