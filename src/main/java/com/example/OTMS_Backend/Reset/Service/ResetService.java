package com.example.OTMS_Backend.Reset.Service;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Login.Repository.LoginRepository;
import jakarta.transaction.Transactional;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ResetService {

    @Autowired
    private LoginRepository repository;
    public ResponseEntity<?> resetpass(String username, LoginEntity newPassword){
        LoginEntity otms=repository.findByUsername(username).orElseThrow(()-> new RuntimeException("user not found"));
        otms.setCurrent_password(newPassword.getCurrent_password());
        JSONObject object=new JSONObject();
        object.put("status","data updated successfully");
        return new ResponseEntity<>(object, HttpStatus.OK);
    }
}
