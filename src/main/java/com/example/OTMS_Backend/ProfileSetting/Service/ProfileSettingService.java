package com.example.OTMS_Backend.ProfileSetting.Service;

import com.example.OTMS_Backend.ProfileSetting.Entity.ProfileSettingEntity;
import com.example.OTMS_Backend.ProfileSetting.Repository.ProfileSettingRepository;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import jakarta.persistence.EntityManager;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class ProfileSettingService {

    @Autowired
    private ProfileSettingRepository repository;


    @PersistenceContext
    private EntityManager entityManager;

    //get all data
    public ResponseEntity<?> getData(String name)
    {
        return new ResponseEntity<>(repository.findNameData(name), HttpStatus.OK);
    }

//    public ResponseEntity<?> getData(String name)
//    {
//        JSONObject json = new JSONObject();
//        json.put("status",repository.findNameData(name));
//        return new ResponseEntity<>(json,HttpStatus.OK);
//    }

//    public ResponseEntity<List<JSONObject>> getData(String name)
//    {
//        List<Object[]> data=repository.findNameData(name);
//        if (data.isEmpty()) {
//            return ResponseEntity.notFound().build(); // Return 404 if no data found
//        }
//        List<JSONObject> jsonResponse = new ArrayList<>();
//
//        for (Object[] row : data) {
//            JSONObject jsonObject = new JSONObject();
//            jsonObject.put("employeeId", row[0]);
//            jsonObject.put("phoneNumber", row[1]);
//            jsonObject.put("roleId", row[2]);
//            jsonObject.put("mailId", row[3]);
//            jsonObject.put("dateOfJoining", row[4]);
//            jsonObject.put("dateOfRetirement", row[5]);
//            jsonObject.put("userRole", row[6]);
//            jsonObject.put("username", row[7]);
//            jsonResponse.add(jsonObject);
//        }
//        return ResponseEntity.ok(jsonResponse);
//    }

    //upload image
    @Transactional
    public String uploadProfileImage(String username, MultipartFile file) {
        try {
            // Convert MultipartFile to byte array
            byte[] imageBytes = file.getBytes();

            // Update the profile_image column in the database
            int updated = entityManager.createNativeQuery(
                            "UPDATE profile_setting SET profile_image = ? WHERE username = ?")
                    .setParameter(1, imageBytes)
                    .setParameter(2, username)
                    .executeUpdate();

            if (updated > 0) {
                return "Image uploaded successfully!";
            } else {
                return "Employee ID not found!";
            }

        } catch (IOException e) {
            return "Failed to upload image: " + e.getMessage();
        }
    }

    //get profile
    // Get profile by employee ID
    public Optional<ProfileSettingEntity> getProfileById(String username) {
        return repository.findByUsername(username);
    }

    public String updateProfileImage(String username, MultipartFile file) {
        Optional<ProfileSettingEntity> profileOpt = repository.findByUsername(username);  // Use findByUsername()

        if (profileOpt.isPresent()) {
            ProfileSettingEntity profile = profileOpt.get();
            try {
                byte[] imageBytes = file.getBytes();
                Blob blob = new SerialBlob(imageBytes);

                profile.setProfileImage(blob);
                repository.save(profile);
                return "Profile image updated successfully!";
            } catch (Exception e) {
                e.printStackTrace();  // Debugging log
                return "Error updating profile image.";
            }
        } else {
            return "User not found!";  // Check username case sensitivity
        }
    }
}
