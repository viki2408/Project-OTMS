package com.example.OTMS_Backend.Login.Controller;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Login.Service.LoginService;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/LoginController")
public class LoginController {

    @Autowired
    private LoginService service;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginEntity loginRequest) {
        Optional<LoginEntity> user = service.findByUsername(loginRequest.getUsername());

        if (user.isPresent() && user.get().getCurrent_password().
                equals(loginRequest.getCurrent_password())) {
            JSONObject obj=new JSONObject();
            obj.put("status","login successful");
            return new ResponseEntity<>(obj.toString(),HttpStatus.OK);
        } else {
            JSONObject obj_fail=new JSONObject();
            obj_fail.put("status","login failed");
            return new ResponseEntity<>(obj_fail.toString(),HttpStatus.OK);
        }
    }


    //    @PostMapping("/login")
//    public ResponseEntity<String> login(@RequestBody LoginEntity loginRequest) {
//        Optional<LoginEntity> user = service.findByUsername(loginRequest.getUsername());
//
//        if (user.isPresent() && user.get().getCurrent_password().equals(loginRequest.getCurrent_password())) {
//            return ResponseEntity.ok("Login Successful");
//        } else {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("login failed");
//        }
//    }

    @PostMapping("/access")
    public ResponseEntity<String> access(@RequestBody Map<String, String> requestBody) {
        String username = requestBody.get("username"); // Extract username from request body
        if (username == null || username.isEmpty()) {
            return ResponseEntity.badRequest().body("{\"error\": \"Username is required\"}");
        }

        Optional<LoginEntity> user = service.findByUsername(username);

        if (user.isPresent()) {
            JSONObject obj = new JSONObject();
            obj.put("role", user.get().getUser_role());  // Include user role in response

            String role = user.get().getUser_role();
            if ("Admin".equalsIgnoreCase(role)) {
                obj.put("access", "Admin access granted");
            } else if ("User".equalsIgnoreCase(role)) {
                obj.put("access", "User access granted");
            } else {
                obj.put("access", "Superuser access granted");
            }
            return ResponseEntity.ok(obj.toString());
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("{\"status\": \"login failed\"}");
    }
//    @GetMapping("/getAll")
//    public ResponseEntity<?> getAll()
//    {
//        return service.get();
//    }
}
