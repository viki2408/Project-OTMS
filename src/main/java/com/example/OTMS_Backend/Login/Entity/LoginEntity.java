package com.example.OTMS_Backend.Login.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "user_table")
public class LoginEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer user_id;
    private String username;
    private String Current_password;
    private String Old_password;
    private String user_role;
    private Integer role_id;
    private String email;
}