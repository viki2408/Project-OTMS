package com.example.OTMS_Backend.TransactionSummary.Service;

import com.example.OTMS_Backend.TransactionSummary.Entity.DataField;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import com.example.OTMS_Backend.TransactionSummary.Repository.DataFieldRepository;
import com.example.OTMS_Backend.TransactionSummary.Repository.TSRepository;
import com.example.OTMS_Backend.TransactionSummary.Repository.TransactionSummaryRepository;
import com.itextpdf.text.Document;
import com.itextpdf.text.*;
import com.itextpdf.text.Font;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.ZoneId;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class TransactionSummaryService {

//    private final TransactionSummaryRepository tsRepository;
//
//    @Autowired
//    public TransactionSummaryService(TransactionSummaryRepository tsRepository) {
//        this.tsRepository = tsRepository;
//    }
//
//    public List<TransactionSummaryEntity> getAllTransactions() {
//        return tsRepository.findAll();  // Correct method name
//    }
//    public byte[] generateTransactionReport() {
//        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
//            Document document = new Document(PageSize.A3.rotate()); // A3 Landscape mode
//            PdfWriter writer = PdfWriter.getInstance(document, out);
//            document.open();
//
//            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
//            Font headerFont = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD);
//            Font cellFont = new Font(Font.FontFamily.HELVETICA, 7);
//
//            Paragraph title = new Paragraph("Transaction History", titleFont);
//            title.setAlignment(Element.ALIGN_CENTER);
//            document.add(title);
//            document.add(Chunk.NEWLINE);
//
//            PdfPTable table = new PdfPTable(21);
//            table.setWidthPercentage(100);
//            table.setSpacingBefore(10f);
//            table.setSpacingAfter(10f);
//
//            float[] columnWidths = new float[21];
//            for (int i = 0; i < columnWidths.length; i++) columnWidths[i] = 2f;
//            table.setWidths(columnWidths);
//
//            String[] headers = {
//                    "Reference Number", "Account Type", "Account Holder Name", "Account Number", "Bank Name",
//                    "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name", "Within Same Bank",
//                    "Transaction Date Time", "Description", "Account Category", "Transaction Branch", "Branch Code",
//                    "Balance After Transaction", "Transaction Mode", "Status", "Currency", "Approved By", "Approval Status"
//            };
//
//            for (String header : headers) {
//                PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
//                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
//                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//                cell.setPadding(3);
//                table.addCell(cell);
//            }
//
//            List<TransactionSummaryEntity> transactions = tsRepository.findAll();
//            for (TransactionSummaryEntity transaction : transactions) {
//                table.addCell(createStyledCell(String.valueOf(transaction.getReferenceNumber()), cellFont));
//                table.addCell(createStyledCell(transaction.getAccountType(), cellFont));
//                table.addCell(createStyledCell(transaction.getAccountHolderName(), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getAccountNumber()), cellFont));
//                table.addCell(createStyledCell(transaction.getBankName(), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getCreditAmount()), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getDebitAmount()), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getTransactionAccountNumber()), cellFont));
//                table.addCell(createStyledCell(transaction.getTransactionBankName(), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getWithinSameBank()), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getTransactionDatetime()), cellFont));
//                table.addCell(createStyledCell(transaction.getDescription(), cellFont));
//                table.addCell(createStyledCell(transaction.getAccountCategory(), cellFont));
//                table.addCell(createStyledCell(transaction.getTransactionBranch(), cellFont));
//                table.addCell(createStyledCell(transaction.getBranchCode(), cellFont));
//                table.addCell(createStyledCell(String.valueOf(transaction.getBalanceAfterTransaction()), cellFont));
//                table.addCell(createStyledCell(transaction.getTransactionMode(), cellFont));
//                table.addCell(createStyledCell(transaction.getStatus(), cellFont));
//                table.addCell(createStyledCell(transaction.getCurrency(), cellFont));
//                table.addCell(createStyledCell(transaction.getApprovedBy(), cellFont));
//                table.addCell(createStyledCell(transaction.getApprovalStatus(), cellFont));
//            }
//
//            document.add(table);
//            document.close();
//
//            return out.toByteArray();
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new byte[0];
//        }
//    }
//
//    private PdfPCell createStyledCell(String content, Font font) {
//        PdfPCell cell = new PdfPCell(new Phrase(content == null ? "" : content, font));
//        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//        cell.setPadding(5);
//        return cell;
//    }
//    public byte[] generateExcelReport() {
//        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
//
//            Sheet sheet = workbook.createSheet("Transaction Report");
//            sheet.setDefaultColumnWidth(20);
//
//            // Create header style
//            CellStyle headerCellStyle = workbook.createCellStyle();
//            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
//            headerFont.setBold(true);
//            headerFont.setFontHeightInPoints((short) 11);
//            headerCellStyle.setFont(headerFont);
//            headerCellStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
//            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//            headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
//            headerCellStyle.setBorderBottom(BorderStyle.THIN);
//            headerCellStyle.setBorderTop(BorderStyle.THIN);
//            headerCellStyle.setBorderLeft(BorderStyle.THIN);
//            headerCellStyle.setBorderRight(BorderStyle.THIN);
//
//            // Create data style
//            CellStyle dataCellStyle = workbook.createCellStyle();
//            dataCellStyle.setBorderBottom(BorderStyle.THIN);
//            dataCellStyle.setBorderTop(BorderStyle.THIN);
//            dataCellStyle.setBorderLeft(BorderStyle.THIN);
//            dataCellStyle.setBorderRight(BorderStyle.THIN);
//            dataCellStyle.setAlignment(HorizontalAlignment.CENTER);
//
//            // Define column headers
//            String[] headers = {
//                    "Reference Number", "Account Type", "Account Holder Name", "Account Number", "Bank Name",
//                    "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name", "Within Same Bank",
//                    "Transaction Date Time", "Description", "Account Category", "Transaction Branch", "Branch Code",
//                    "Balance After Transaction", "Transaction Mode", "Status", "Currency", "Approved By", "Approval Status"
//            };
//
//            // Create header row
//            Row headerRow = sheet.createRow(0);
//            for (int i = 0; i < headers.length; i++) {
//                Cell cell = headerRow.createCell(i);
//                cell.setCellValue(headers[i]);
//                cell.setCellStyle(headerCellStyle);
//            }
//
//            // Fetch data from the database
//            List<TransactionSummaryEntity> transactions =tsRepository.findAll();
//
//            // Fill data rows
//            int rowNum = 1;
//            for (TransactionSummaryEntity transaction : transactions) {
//                Row row = sheet.createRow(rowNum++);
//                row.createCell(0).setCellValue(transaction.getReferenceNumber());
//                row.createCell(1).setCellValue(transaction.getAccountType());
//                row.createCell(2).setCellValue(transaction.getAccountHolderName());
//                row.createCell(3).setCellValue(transaction.getAccountNumber());
//                row.createCell(4).setCellValue(transaction.getBankName());
//                row.createCell(5).setCellValue(transaction.getCreditAmount().toString());
//                row.createCell(6).setCellValue(transaction.getDebitAmount().toString());
//                row.createCell(7).setCellValue(transaction.getTransactionAccountNumber());
//                row.createCell(8).setCellValue(transaction.getTransactionBankName());
//                row.createCell(9).setCellValue(transaction.getWithinSameBank());
//                row.createCell(10).setCellValue(transaction.getTransactionDatetime().toString());
//                row.createCell(11).setCellValue(transaction.getDescription());
//                row.createCell(12).setCellValue(transaction.getAccountCategory());
//                row.createCell(13).setCellValue(transaction.getTransactionBranch());
//                row.createCell(14).setCellValue(transaction.getBranchCode());
//                row.createCell(15).setCellValue(transaction.getBalanceAfterTransaction().toString());
//                row.createCell(16).setCellValue(transaction.getTransactionMode());
//                row.createCell(17).setCellValue(transaction.getStatus());
//                row.createCell(18).setCellValue(transaction.getCurrency());
//                row.createCell(19).setCellValue(transaction.getApprovedBy());
//                row.createCell(20).setCellValue(transaction.getApprovalStatus());
//
//                // Apply data cell style
//                for (int i = 0; i < headers.length; i++) {
//                    row.getCell(i).setCellStyle(dataCellStyle);
//                }
//            }
//
//            workbook.write(out);
//            return out.toByteArray();
//
//        } catch (IOException e) {
//            e.printStackTrace();
//            return new byte[0];
//        }
//    }
//    public boolean updateTransactionStatusToProcessing(long ReferenceNumber) {
//        int rowsUpdated = tsRepository.updateStatusToProcessing(ReferenceNumber);
//        return rowsUpdated > 0;
//    }


    private final TSRepository tsRepository;
    private final DataFieldRepository dataFieldRepository;
    private final TransactionSummaryRepository summaryRepo;

    @Autowired
    public TransactionSummaryService    (
            TSRepository tsRepository,
            DataFieldRepository dataFieldRepository,
            TransactionSummaryRepository summaryRepo
    ) {
        this.tsRepository = tsRepository;
        this.dataFieldRepository = dataFieldRepository;
        this.summaryRepo = summaryRepo;
    }




    public List<TransactionSummaryEntity> getAllTransactions() {
        return tsRepository.findAll();  // Correct method name
    }
    public byte[] generateTransactionReport() {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A3.rotate()); // A3 Landscape mode
            PdfWriter writer = PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
            Font headerFont = new Font(Font.FontFamily.HELVETICA, 8, Font.BOLD);
            Font cellFont = new Font(Font.FontFamily.HELVETICA, 7);

            Paragraph title = new Paragraph("Transaction History", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            PdfPTable table = new PdfPTable(19);
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);

            float[] columnWidths = new float[19];
            for (int i = 0; i < columnWidths.length; i++) columnWidths[i] = 2f;
            table.setWidths(columnWidths);

            String[] headers = {
                    "Reference Number", "Account Type", "Account Holder Name", "Account Number", "Bank Name",
                    "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name", "Within Same Bank",
                    "Transaction Date Time", "Description", "Account Category", "Transaction Branch", "Branch Code",
                    "Balance After Transaction", "Transaction Mode", "Status", "Currency"
            };

            for (String header : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
                cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setPadding(3);
                table.addCell(cell);
            }

            List<TransactionSummaryEntity> transactions = tsRepository.findAll();
            for (TransactionSummaryEntity transaction : transactions) {
                table.addCell(createStyledCell(String.valueOf(transaction.getReferenceNumber()), cellFont));
                table.addCell(createStyledCell(transaction.getAccountType(), cellFont));
                table.addCell(createStyledCell(transaction.getAccountHolderName(), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getAccountNumber()), cellFont));
                table.addCell(createStyledCell(transaction.getBankName(), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getCreditAmount()), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getDebitAmount()), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getTransaction_Account_Number()), cellFont));
                table.addCell(createStyledCell(transaction.getTransactionBankName(), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getWithinSameBank()), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getTransactionDatetime()), cellFont));
                table.addCell(createStyledCell(transaction.getDescription(), cellFont));
                table.addCell(createStyledCell(transaction.getAccountCategory(), cellFont));
                table.addCell(createStyledCell(transaction.getTransactionBranch(), cellFont));
                table.addCell(createStyledCell(transaction.getBranchCode(), cellFont));
                table.addCell(createStyledCell(String.valueOf(transaction.getBalanceAfterTransaction()), cellFont));
                table.addCell(createStyledCell(transaction.getTransactionMode(), cellFont));
                table.addCell(createStyledCell(transaction.getStatus(), cellFont));
                table.addCell(createStyledCell(transaction.getCurrency(), cellFont));
//                table.addCell(createStyledCell(transaction.getApprovedBy(), cellFont));
//                table.addCell(createStyledCell(transaction.getApprovalStatus(), cellFont));
            }

            document.add(table);
            document.close();

            return out.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return new byte[0];
        }
    }

    private PdfPCell createStyledCell(String content, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(content == null ? "" : content, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5);
        return cell;
    }
    public byte[] generateExcelReport() {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Transaction Report");
            sheet.setDefaultColumnWidth(20);

            // Create header style
            CellStyle headerCellStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 11);
            headerCellStyle.setFont(headerFont);
            headerCellStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
            headerCellStyle.setBorderBottom(BorderStyle.THIN);
            headerCellStyle.setBorderTop(BorderStyle.THIN);
            headerCellStyle.setBorderLeft(BorderStyle.THIN);
            headerCellStyle.setBorderRight(BorderStyle.THIN);

            // Create data style
            CellStyle dataCellStyle = workbook.createCellStyle();
            dataCellStyle.setBorderBottom(BorderStyle.THIN);
            dataCellStyle.setBorderTop(BorderStyle.THIN);
            dataCellStyle.setBorderLeft(BorderStyle.THIN);
            dataCellStyle.setBorderRight(BorderStyle.THIN);
            dataCellStyle.setAlignment(HorizontalAlignment.CENTER);

            // Define column headers
            String[] headers = {
                    "Reference Number", "Account Type", "Account Holder Name", "Account Number", "Bank Name",
                    "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name", "Within Same Bank",
                    "Transaction Date Time", "Description", "Account Category", "Transaction Branch", "Branch Code",
                    "Balance After Transaction", "Transaction Mode", "Status", "Currency"
            };

            // Create header row
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerCellStyle);
            }

            // Fetch data from the database
            List<TransactionSummaryEntity> transactions =tsRepository.findAll();

            // Fill data rows
            int rowNum = 1;
            for (TransactionSummaryEntity transaction : transactions) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(transaction.getReferenceNumber());
                row.createCell(1).setCellValue(transaction.getAccountType());
                row.createCell(2).setCellValue(transaction.getAccountHolderName());
                row.createCell(3).setCellValue(transaction.getAccountNumber());
                row.createCell(4).setCellValue(transaction.getBankName());
                row.createCell(5).setCellValue(transaction.getCreditAmount().toString());
                row.createCell(6).setCellValue(transaction.getDebitAmount().toString());
                row.createCell(7).setCellValue(transaction.getTransaction_Account_Number());
                row.createCell(8).setCellValue(transaction.getTransactionBankName());
                row.createCell(9).setCellValue(transaction.getWithinSameBank());
                row.createCell(10).setCellValue(transaction.getTransactionDatetime().toString());
                row.createCell(11).setCellValue(transaction.getDescription());
                row.createCell(12).setCellValue(transaction.getAccountCategory());
                row.createCell(13).setCellValue(transaction.getTransactionBranch());
                row.createCell(14).setCellValue(transaction.getBranchCode());
                row.createCell(15).setCellValue(transaction.getBalanceAfterTransaction().toString());
                row.createCell(16).setCellValue(transaction.getTransactionMode());
                row.createCell(17).setCellValue(transaction.getStatus());
                row.createCell(18).setCellValue(transaction.getCurrency());
//                row.createCell(19).setCellValue(transaction.getApprovedBy());
//                row.createCell(20).setCellValue(transaction.getApprovalStatus());

                // Apply data cell style
                for (int i = 0; i < headers.length; i++) {
                    row.getCell(i).setCellStyle(dataCellStyle);
                }
            }

            workbook.write(out);
            return out.toByteArray();

        } catch (IOException e) {
            e.printStackTrace();
            return new byte[0];
        }
    }
    public boolean updateTransactionStatusToProcessing(long ReferenceNumber) {
        int rowsUpdated = tsRepository.updateStatusToProcessing(ReferenceNumber);
        return rowsUpdated > 0;
    }
    public List<DataField> getAllDataFields() {
        return dataFieldRepository.findAll();
    }
    public String transferData(Long referenceNumber) {
        Optional<DataField> dataOpt = dataFieldRepository.findById(referenceNumber);
        if (!dataOpt.isPresent()) {
            throw new NoSuchElementException("Reference Number not found");
        }

        DataField df = dataOpt.get();
        TransactionSummaryEntity ts = new TransactionSummaryEntity();

        ts.setReferenceNumber(df.getReferenceNumber());
        ts.setAccountType(df.getAccountType());
        ts.setAccountHolderName(df.getAccountHolderName());
        ts.setAccountNumber(df.getAccountNumber());
        ts.setBankName(df.getBankName());
        ts.setCreditAmount(df.getCreditAmount());
        ts.setDebitAmount(df.getDebitAmount());
        ts.setTransaction_Account_Number(df.getTransactionAccountNumber());
        ts.setTransactionBankName(df.getTransactionBankName());
        ts.setWithinSameBank(df.getWithinSameBank());
        ts.setTransactionDatetime(
                df.getTransactionDate().toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDateTime()
        );


        ts.setDescription(df.getDescription());
        ts.setNoOfTransactions(df.getNumberOfTransactions());
        ts.setAccountCategory(df.getAccountCategory());
        ts.setTransactionBranch(df.getTransactionBranch());
        ts.setBranchCode(df.getBranchCode());

        // Set default or computed fields
        //  ts.setUserId(1);
        ts.setUsername("SystemUser");
        ts.setBalanceAfterTransaction(df.getCreditAmount().subtract(df.getDebitAmount()));
        ts.setTransactionMode("NEFT");
        ts.setStatus("Completed");
        ts.setCurrency("INR");
//        ts.setApprovedBy("System");
//        ts.setApprovalStatus("Approved");

        summaryRepo.save(ts);

        return "Data transferred successfully";
    }
    public String transferMultiple(List<Long> referenceNumbers) {
        for (Long ref : referenceNumbers) {
            transferData(ref); // reuses your existing method
        }
        return "All data transferred successfully.";
    }

}

