package com.example.OTMS_Backend.TransactionSummary.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "Data_field")

public class DataField {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private Long Reference_Number;
    private String Account_Type;
    private String Account_Holder_Name;
    private Long Account_Number;
    private String Bank_Name;
    private BigDecimal Credit_Amount;
    private BigDecimal Debit_Amount;
    private long Transaction_Account_Number;
    private String Transaction_Bank_Name;
    private Boolean Within_Same_Bank;
    private Date Transaction_Date;
    private String Description;
    private Integer Number_Of_Transactions;
    private String Account_Category;
    private String Transaction_Branch;
    @Column(name = "branch_code")
    private String branchCode;
    public Long getReferenceNumber() { return Reference_Number; }
    public String getAccountType() { return Account_Type; }
    public String getAccountHolderName() { return Account_Holder_Name; }
    public Long getAccountNumber() { return Account_Number; }
    public String getBankName() { return Bank_Name; }
    public BigDecimal getCreditAmount() { return Credit_Amount; }
    public BigDecimal getDebitAmount() { return Debit_Amount; }
    public Long getTransactionAccountNumber() { return Transaction_Account_Number; }
    public String getTransactionBankName() { return Transaction_Bank_Name; }
    public Boolean getWithinSameBank() { return Within_Same_Bank; }
    public Date getTransactionDate() { return Transaction_Date; }
    public String getDescription() { return Description; }
    public Integer getNumberOfTransactions() { return Number_Of_Transactions; }
    public String getAccountCategory() { return Account_Category; }
    public String getTransactionBranch() { return Transaction_Branch; }
    public String getBranchCode() { return branchCode; }
}
