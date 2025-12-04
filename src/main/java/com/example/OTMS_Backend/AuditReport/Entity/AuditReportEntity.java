package com.example.OTMS_Backend.AuditReport.Entity;
import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "audit_report")
public class AuditReportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(nullable = false)
    private Integer entry_id;

    @Column(nullable = false, length = 100)
    private String username;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    @JsonIgnore
    private LoginEntity user;
    @Column(name = "user_id", insertable = false, updatable = false)
    private Integer user_id;

    @Column(nullable = false, length = 50)
    private String user_role;

    @Column(nullable = false, length = 50, unique = true)
    private String branch_code;

    @Column(nullable = false, length = 45)
    private String ip_address;

    @Column(nullable = false)
    private LocalDate login_date;

    @Column(nullable = false)
    private LocalTime login_time;

    // Setter method to ensure user_id is set
    public void setUser(LoginEntity user) {
        this.user = user;
        if (user != null) {
            this.user_id = user.getUser_id();
        }
    }
}