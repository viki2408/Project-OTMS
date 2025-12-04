package com.example.OTMS_Backend.Dashboard.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Data
@Entity
@Table(name = "data_field")
public class DashboardEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Reference_Number;
    private String Account_Type;
    private String Account_Holder_Name;
    private Long Account_Number;
    private String Bank_Name;
    private Double Credit_Amount;
    private Double Debit_Amount;
    private Long Transaction_Account_Number;
    private String Transaction_Bank_Name;
    private Integer Within_Same_Bank;
    //private Date Transaction_Date;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "Transaction_Date")
    private Date Transaction_Date;
    private String Description;
    private Integer Number_Of_Transactions;
    private String Account_Category;
//    private String employee_id;
//    private String Employee_Role;
    private String Transaction_Branch;
    private String branch_code;
}
