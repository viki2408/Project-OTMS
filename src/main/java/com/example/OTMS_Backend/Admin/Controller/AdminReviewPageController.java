package com.example.OTMS_Backend.Admin.Controller;

import com.example.OTMS_Backend.Admin.Requests.AdminReviewResponse;
import com.example.OTMS_Backend.Admin.Service.AdminReviewPageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/adminReviewPage")
public class AdminReviewPageController {
    @Autowired
    private AdminReviewPageService adminReviewPageService;

    @GetMapping("/review/{accountNumber}")
    public ResponseEntity<AdminReviewResponse> getReviewPage(@PathVariable Long accountNumber) {
        AdminReviewResponse reviewData = adminReviewPageService.getReviewPageData(accountNumber);
        return ResponseEntity.ok(reviewData);
    }
}
