package com.example.OTMS_Backend.Admin.Requests;

import lombok.Data;

@Data
public class AdminReviewResponse {
    private String accountHolderName;
    private String accountStatus;
    private String verificationStatus;
    private byte[] panCardImage; // This is the path or URL to the image file
}
