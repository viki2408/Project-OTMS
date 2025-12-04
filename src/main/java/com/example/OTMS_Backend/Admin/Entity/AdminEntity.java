package com.example.OTMS_Backend.Admin.Entity;

import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Admins")
public class AdminEntity {
    @Id
    @Column(name = "Account_Number", nullable = false, unique = true)
    private Long accountNumber;

    @Column(name = "ACCOUNT_HOLDER_NAME", nullable = false, length = 100)
    private String accountHolderName;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACCOUNT_STATUS", columnDefinition = "ENUM('Active','Suspended','Disabled') DEFAULT 'Active'")
    private AccountStatus accountStatus = AccountStatus.Active;

    @Column(name = "TYPE_OF_ALERT", nullable = false, length = 50)
    private String typeOfAlert;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAN_VERIFICATION_STATUS", columnDefinition = "ENUM('Verified','Pending','UnVerified') DEFAULT 'Pending'")
    private PanVerificationStatus panVerificationStatus = PanVerificationStatus.Pending;

    @Enumerated(EnumType.STRING)
    @Column(name = "VERIFICATION_STATUS", columnDefinition = "ENUM('DONE','REVIEW','FAILED') DEFAULT 'REVIEW'",nullable = true)
    private VerificationStatus verificationStatus = VerificationStatus.REVIEW;

    // Setting up the Foreign Key Relationship
    @OneToOne
    @JoinColumn(name = "Account_Number", referencedColumnName = "Account_Number", insertable = false, updatable = false)
    private TransactionSummaryEntity transactionSummary;

    @Column(name = "user_id", nullable = false, length = 100)
    private Integer userId;

    // ENUMS
    public enum AccountStatus {
        Active,
        Suspended,
        Disabled
    }

    public enum PanVerificationStatus {
        Verified,
        Pending,
        UnVerified
    }

    public enum VerificationStatus {
        DONE,
        REVIEW,
        FAILED
    }
}
