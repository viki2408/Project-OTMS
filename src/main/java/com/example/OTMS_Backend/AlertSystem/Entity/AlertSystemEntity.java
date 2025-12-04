package com.example.OTMS_Backend.AlertSystem.Entity;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Blob;
import java.time.LocalDateTime;

@Entity
@Table(name = "alert_system")
@Data
public class AlertSystemEntity {
    @Id
    @Column(name = "Reference_Number")
    private Long referenceNumber;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Column(name = "Account_Number", nullable = false, unique = true)
    private Long accountNumber;

    @Column(name = "Account_Holder_Name", length = 255)
    private String accountHolderName;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_method", columnDefinition = "ENUM('SMS','Email') default 'SMS'")
    private DeliveryMethod deliveryMethod = DeliveryMethod.SMS;

    @Column(name = "Status", length = 50, columnDefinition = "VARCHAR(50) CHECK (Status IN ('Review', 'Submit')) DEFAULT 'Review'")
    private String status = "Review";

    @Lob
    @Column(name = "proof")
    private byte[] proof;


    @ManyToOne
    @JoinColumn(name = "Reference_Number", referencedColumnName = "Reference_Number", insertable = false, updatable = false)
    private TransactionSummaryEntity transactionSummary;

    //Dinesh
    public enum DeliveryMethod {
        SMS,
        Email
    }

    public enum Status {
        REVIEW,
        SUBMIT
    }
}
