package com.example.OTMS_Backend.Dashboard.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "branch")
public class BranchCount {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String branch_code;
    private String branch_name;
    private String branch_address;
    private String manager_name;
    private String manager_email;
}
