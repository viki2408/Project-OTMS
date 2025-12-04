package com.example.OTMS_Backend.Login.Entity;

import com.example.OTMS_Backend.AuditReport.Entity.BranchEntity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "user_table")
public class LoginEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // match DB auto increment
    private Integer user_id;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String current_password;

    @Column(columnDefinition = "TEXT")
    private String old_password;

    @Column(nullable = false, length = 50)
    private String user_role;

    @Column(nullable = false)
    private Integer role_iD;

    @Column(name = "email", unique = true, length = 255)
    private String email;

    @Column(nullable = false, length = 50)
    private String branch_code;

    @Column(nullable = false, length = 100)
    private String branch_name;

    @ManyToOne
    @JoinColumn(name = "branch_code", referencedColumnName = "branch_code", insertable = false, updatable = false)
    private BranchEntity branch;
}