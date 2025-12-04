package com.example.OTMS_Backend.TransactionSummary.Entity;

//import jakarta.persistence.*;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.Date;
//
//@Entity
//@Table(name = "transaction_summary")
//@Getter
//@Setter
//@NoArgsConstructor
//public class TransactionSummaryEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
////    @Column(name = "Account_Number")
////    private  Long Account_Number;
////
////    @Column(name = "Account_Holder_Name")
////    private String Account_Holder_Name;
////
////    @Column(name = "credit_amount")
////    BigDecimal credit_amount;
////
////    @Column(name = "debit_amount")
////    BigDecimal  debit_amount;
////
//    @Column(name = "Transaction_Account_Number")
//    private Long  TransactionAccountNumber;
//    //
////    @Column(name = "Reference_Number")
////    private Long Reference_Number;
////
////    @Column(name = "status")
////    private String status;
////
////    @Column(name = "Transaction_Datetime", nullable = false)
////    private LocalDateTime transactionDatetime;
////
//    @Column(name = "No_of_transactions")
//    int No_of_transactions;
//
//    @Column(name = "Reference_Number")
//    private Long ReferenceNumber;
//
//    @Column(name = "Account_Type", length = 50)
//    private String accountType;
//
//    @Column(name = "Account_Holder_Name", length = 255)
//    private String AccountHolderName;
//
//    @Column(name = "Account_Number")
//    private Long AccountNumber;
//
//    @Column(name = "Bank_Name", length = 100)
//    private String bankName;
//
//    @Column(name = "Credit_Amount", precision = 15, scale = 2)
//    private BigDecimal CreditAmount;
//
//    @Column(name = "Debit_Amount", precision = 15, scale = 2)
//    private BigDecimal DebitAmount;
//
////    @Column(name = "Transaction_Account_Number")
////    private Long Transaction_Account_Numberr;
//
//    @Column(name = "Transaction_Bank_Name", length = 100)
//    private String transactionBankName;
//
//    @Column(name = "Within_Same_Bank",columnDefinition = "BOOLEAN")
//    private Boolean withinSameBank;
//
//    @Column(name = "Transaction_Datetime", nullable = false)
//    private LocalDateTime transactionDatetime;
//
//    @Column(name = "Description", columnDefinition = "TEXT")
//    private String description;
//
//    @Column(name = "Account_Category", length = 100)
//    private String accountCategory;
//
//    @Column(name = "Transaction_Branch", length = 100)
//    private String transactionBranch;
//
//    @Column(name = "branch_code", length = 50, nullable = false)
//    private String branchCode;
//
//    @Column(name = "Balance_After_Transaction", precision = 15, scale = 2)
//    private BigDecimal balanceAfterTransaction;
//
//    @Column(name = "Transaction_Mode", length = 50)
//    private String transactionMode;
//
//    @Column(name = "Status", length = 15,columnDefinition = "VARCHAR(15) DEFAULT '-'")
//    private String status;
//
//    @Column(name = "Currency", length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'INR'")
//    private String currency;
//
//    @Column(name = "Approved_By", length = 255)
//    private String approvedBy;
//
//    @Column(name = "Approval_Status", length = 50)
//    private String approvalStatus;
//}
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_summary")
@Getter
@Setter
@NoArgsConstructor
public class TransactionSummaryEntity {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "Reference_Number")
    private Long ReferenceNumber;

    @Column(name = "Account_Type", length = 50)
    private String accountType;

    @Column(name = "Account_Holder_Name", length = 255)
    private String AccountHolderName;

    @Column(name = "Account_Number")
    private Long AccountNumber;

    @Column(name = "Bank_Name", length = 100)
    private String bankName;

    @Column(name = "Credit_Amount", precision = 15, scale = 2)
    private BigDecimal creditAmount;

    @Column(name = "Debit_Amount", precision = 15, scale = 2)
    private BigDecimal debitAmount;

    @Column(name = "Transaction_Account_Number")
    private Long Transaction_Account_Number;

    @Column(name = "Transaction_Bank_Name", length = 100)
    private String transactionBankName;

    @Column(name = "Within_Same_Bank",columnDefinition = "BOOLEAN")
    private Boolean WithinSameBank;

    @Column(name = "Transaction_Datetime", nullable = false)
    private LocalDateTime transactionDatetime;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "Account_Category", length = 100)
    private String accountCategory;

    @Column(name = "Transaction_Branch", length = 100)
    private String transactionBranch;

    @Column(name = "branch_code", length = 50, nullable = false)
    private String branchCode;

    @Column(name = "Balance_After_Transaction", precision = 15, scale = 2)
    private BigDecimal balanceAfterTransaction;

    @Column(name = "Transaction_Mode", length = 50)
    private String transactionMode;

    @Column(name = "Status", length = 15,columnDefinition = "VARCHAR(15) DEFAULT '-'")
    private String status;

    @Column(name = "Currency", length = 10, columnDefinition = "VARCHAR(10) DEFAULT 'INR'")
    private String currency;

    @Column(name = "Number_of_transactions")
    int NoOfTransactions;


}
