package com.example.OTMS_Backend.Login.Service;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Login.Repository.LoginRepository;
import jakarta.transaction.Transactional;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@Transactional
public class LoginService {

    @Autowired
    private LoginRepository repository;

    public Optional<LoginEntity> findByUsername(String username) {
        return repository.findByUsername(username);
    }

//    public ResponseEntity<?> get()
//    {
//        return new ResponseEntity<>(repository.findAll(),HttpStatus.OK);
//    }
}
