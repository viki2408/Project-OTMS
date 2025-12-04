package com.example.OTMS_Backend.Others.Controller;

import com.example.OTMS_Backend.Others.Service.OthersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("table")
public class OthersController {
    @Autowired
    private OthersService otherservice;

    @GetMapping("/download-table")
    public String downloadTable(@RequestParam String tableName) {
        return otherservice.createExcelFile(tableName);
    }
}
