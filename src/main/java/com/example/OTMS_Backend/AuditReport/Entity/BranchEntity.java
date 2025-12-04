package com.example.OTMS_Backend.AuditReport.Entity;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "branch")
public class BranchEntity {
    @Id
    @Column(name = "branch_code", length = 50)
    private String branch_code;

    @Column(name = "branch_name", nullable = false, length = 100)
    private String branch_name;

    @Column(name = "branch_address", nullable = false, columnDefinition = "TEXT")
    private String branch_address;

    @Column(name = "manager_name", nullable = false, length = 50)
    private String manager_name;

    @Column(name = "manager_email", nullable = false, unique = true, length = 100)
    private String manager_email;
}
