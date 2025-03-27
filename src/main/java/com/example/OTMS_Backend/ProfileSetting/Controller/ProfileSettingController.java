package com.example.OTMS_Backend.ProfileSetting.Controller;

import com.example.OTMS_Backend.ProfileSetting.Entity.ProfileSettingEntity;
import com.example.OTMS_Backend.ProfileSetting.Service.ProfileSettingService;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;


@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/ProfileSettingController")
public class ProfileSettingController {

    @Autowired
    private ProfileSettingService service;

    @GetMapping("/getData")
    public ResponseEntity<?> read(@RequestParam String name)
    {
        return service.getData(name);
    }

//    @GetMapping("/getData")
//    public ResponseEntity<List<JSONObject>> read(@RequestParam String name)
//    {
////        List<ProfileSettingEntity> data=service.getData(name);
////        return new ResponseEntity<>(data,HttpStatus.OK);
//        return service.getData(name);
//    }

//    @GetMapping("/getData")
//    public ResponseEntity<?> read(@RequestParam String name)
//    {
//        return service.getData(name);
//    }

    //upload image
    @PostMapping("/uploadImage/{username}")
    public ResponseEntity<String> uploadProfileImage(@PathVariable String username, @RequestParam("image") MultipartFile file) {
        String response = service.uploadProfileImage(username, file);
        return ResponseEntity.ok(response);
    }

    //get profile
    @GetMapping("/getImage/{username}")
    public ResponseEntity<byte[]> getProfileImage(@PathVariable String username) {
        Optional<ProfileSettingEntity> profile = service.getProfileById(username);

        if (profile.isPresent() && profile.get().getProfileImage() != null) {
            try {
                byte[] imageData = profile.get().getProfileImage().getBytes(1, (int) profile.get().getProfileImage().length());
                HttpHeaders headers = new HttpHeaders();
                headers.add("Content-Type", "image/jpeg");  // Change if PNG or other formats
                return new ResponseEntity<>(imageData, headers, HttpStatus.OK);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //update image
    @PostMapping("/updateImage/{username}")
    public ResponseEntity<String> updateProfileImage(@PathVariable String username, @RequestParam("image") MultipartFile file) {
        String response = service.updateProfileImage(username, file);
        return ResponseEntity.ok(response);
    }
}
