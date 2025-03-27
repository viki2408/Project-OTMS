package com.example.OTMS_Backend.AlertSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;

@Data
@Entity
@Table(name = "alert_system")
public class AlertSystemEntity {
    @Id
    private Integer user_id;
    private long Account_Number;
    private long Reference_Number;
    private String user_name;
    private String email;
    private long phone_number;
    private String ACCOUNT_HOLDER_NAME;
    private String alert_message;
    private Date date_time;
    @Enumerated(EnumType.STRING)
    private DeliveryMethod deliveryMethod = DeliveryMethod.SMS;
}
