package com.example.OTMS_Backend.AlertFilter.Entity;
import com.example.OTMS_Backend.AlertSystem.Entity.*;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "alert_filter")
public class AlertFilterEntity {
    @Id
    @Column(name = "Reference_Number", nullable = false, unique = true)
    private Long referenceNumber;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Column(name = "alert_open", length = 255)
    private String alertOpen;

    @Column(name = "alert_process", length = 255)
    private String alertProcess;

    @Column(name = "alert_close", length = 255)
    private String alertClose;

    @ManyToOne
    @JoinColumn(name = "Reference_Number", referencedColumnName = "Reference_Number", insertable = false, updatable = false)
    private AlertSystemEntity alertSystem;

}
