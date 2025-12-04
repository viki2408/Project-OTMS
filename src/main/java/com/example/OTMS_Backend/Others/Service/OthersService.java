package com.example.OTMS_Backend.Others.Service;

import com.example.OTMS_Backend.Others.Controller.OthersController;
import org.springframework.beans.factory.annotation.Autowired;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@Service

public class OthersService {
    @Autowired
    private DataSource dataSource;

    public String createExcelFile(String tableName) {
        try (Connection conn = dataSource.getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet resultSet = metaData.getTables(null, null, tableName, new String[] {"TABLE"});

            if (resultSet.next()) {
                Workbook workbook = new XSSFWorkbook();
                Sheet sheet = workbook.createSheet(tableName);

                try (Statement stmt = conn.createStatement(); ResultSet tableResultSet = stmt.executeQuery("SELECT * FROM " + tableName)) {
                    // Write column names
                    Row row = sheet.createRow(0);
                    for (int i = 1; i <= tableResultSet.getMetaData().getColumnCount(); i++) {
                        Cell cell = row.createCell(i - 1);
                        cell.setCellValue(tableResultSet.getMetaData().getColumnName(i));
                    }

                    // Write data
                    int rowCount = 1;
                    while (tableResultSet.next()) {
                        row = sheet.createRow(rowCount++);
                        for (int i = 1; i <= tableResultSet.getMetaData().getColumnCount(); i++) {
                            Cell cell = row.createCell(i - 1);
                            cell.setCellValue(tableResultSet.getString(i));
                        }
                    }
                }

                File file = new File(tableName + ".xlsx");
                try (FileOutputStream outputStream = new FileOutputStream(file)) {
                    workbook.write(outputStream);
                }

                return "File created successfully";
            } else {
                return "Table does not exist";
            }
        } catch (SQLException e) {
            return "Error creating Excel file: " + e.getMessage();
        } catch (IOException e) {
            return "Error creating Excel file: " + e.getMessage();
        }
    }
}
