package com.example.OTMS_Backend.ProfileSetting.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Blob;
import java.util.Date;

@Data
@Entity
@Table(name="profile_setting")
public class ProfileSettingEntity {
//    @Id
////    @Column(name = "employee_id", length = 50)
//    private String employeeId;

    @Lob
//    @Column(name = "profile_image")
    private Blob profileImage;

    //    @Column(name="username",length = 100)
    private String username;

//    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Id
//    @Column(name = "role_id", nullable = false)
    private Integer roleId;

//    @Column(name = "mail_id", nullable = false, unique = true, length = 100)
    private String mailId;

//    @Column(name = "date_of_joining", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateOfJoining;

//    @Column(name = "date_of_retirement")
    @Temporal(TemporalType.DATE)
    private Date dateOfRetirement;

//    @Column(name = "user_role", nullable = false, length = 50)
    private String userRole;

}
