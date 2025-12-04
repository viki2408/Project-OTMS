package com.example.OTMS_Backend.Dashboard.Service;

import com.example.OTMS_Backend.AlertFilter.Repository.AlertFilterRepository;
import com.example.OTMS_Backend.Dashboard.Entity.DashboardEntity;
import com.example.OTMS_Backend.Dashboard.Repository.BranchRepository;
import com.example.OTMS_Backend.Dashboard.Repository.DashboardRepository;

import com.example.OTMS_Backend.TransactionSummary.Repository.TransactionSummaryRepository;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import org.json.simple.JSONObject;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class DashboardService {
    @Autowired
    public DashboardRepository repository;

    @Autowired
    public BranchRepository branchRepo;

    @Autowired
    public TransactionSummaryRepository transactionRepo;

    @Autowired
    public AlertFilterRepository alertRepo;

    @Autowired
    private JavaMailSender javaMailSender;

    public ResponseEntity<?>countTransaction(){
        int count=repository.calTransCount();
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("total_transaction_count",count);


        return new ResponseEntity<>(jsonObject, HttpStatus.OK);
    }

    public ResponseEntity<?> countBranch(){
        int count =branchRepo.calBranchCount();
        JSONObject jsonObject= new JSONObject();
        jsonObject.put("total_branch_count", count);
        return  new ResponseEntity<>(jsonObject, HttpStatus.OK);
    }

    //Rishika
    public List<DashboardEntity> getAllData() {

        List<DashboardEntity> transactions = repository.findAll();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        for (DashboardEntity transaction : transactions) {
            String formattedDate = formatter.format(transaction.getTransaction_Date());
            // Assuming you have a setter method for Transaction_Date
            transaction.setTransaction_Date(Date.valueOf(formattedDate));
        }
        return repository.findAll();
    }

//    public Optional<DashboardEntity> getTransactionByReferenceNumber(BigInteger referenceNumber) {
//        return repository.findById(referenceNumber);
//    }

    public Page<DashboardEntity> paging(int page, int size) {
        // Remove the page - 1 adjustment
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    //pdf service
    public byte[] generateTransactionReport() {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);
            document.setMargins(25, 25, 35, 25);
            PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA);


            document.add(new Paragraph("Transaction History")
                    .setFont(font).setFontSize(14).setBold().setTextAlignment(TextAlignment.CENTER));


            float[] columnWidths = new float[13];
            Arrays.fill(columnWidths, 2);
            Table table = new Table(UnitValue.createPercentArray(columnWidths)).useAllAvailableWidth();

//            String[] headers = { "Reference Number", "Account Type", "Account Holder Name", "Account Number",
//                    "Bank Name", "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name",
//                    "Transaction Date", "Account Category", "Employee ID", "Employee Role", "Transaction Branch", "Branch Code" };

            String[] headers = { "Reference Number", "Account Type", "Account Holder Name", "Account Number",
                    "Bank Name", "Credit Amount", "Debit Amount", "Transaction Account Number", "Transaction Bank Name",
                    "Transaction Date", "Account Category", "Transaction Branch", "Branch Code" };

            for (String header : headers) {
                table.addHeaderCell(new Cell().add(new Paragraph(header == null ? "" : header).setFont(font)
                                .setFontSize(4).setBold().setTextAlignment(TextAlignment.CENTER))
                        .setBackgroundColor(ColorConstants.LIGHT_GRAY).setPadding(3));
            }

            List<DashboardEntity> transactions = repository.findAll();


            for (DashboardEntity transaction : transactions) {
                Color rowColor= ColorConstants.WHITE;
                table.addCell(createStyledCell(String.valueOf(transaction.getReference_Number()), rowColor));
                table.addCell(createStyledCell(transaction.getAccount_Type(), rowColor));
                table.addCell(createStyledCell(transaction.getAccount_Holder_Name(), rowColor));
                table.addCell(createStyledCell(String.valueOf(transaction.getAccount_Number()), rowColor));
                table.addCell(createStyledCell(transaction.getBank_Name(), rowColor));
                table.addCell(createStyledCell(String.valueOf(transaction.getCredit_Amount()), rowColor));
                table.addCell(createStyledCell(String.valueOf(transaction.getDebit_Amount()), rowColor));
                table.addCell(createStyledCell(String.valueOf(transaction.getTransaction_Account_Number()), rowColor));
                table.addCell(createStyledCell(transaction.getTransaction_Bank_Name(), rowColor));
                table.addCell(createStyledCell(String.valueOf(transaction.getTransaction_Date()), rowColor));
                table.addCell(createStyledCell(transaction.getAccount_Category(), rowColor));
//                table.addCell(createStyledCell(String.valueOf(transaction.getEmployee_id()), rowColor));
//                table.addCell(createStyledCell(transaction.getEmployee_Role(), rowColor));
                table.addCell(createStyledCell(transaction.getTransaction_Branch(), rowColor));
                table.addCell(createStyledCell(transaction.getBranch_code(), rowColor));
            }


            document.add(table);
            document.close();
            return addPageNumbers(out.toByteArray());
        } catch (Exception e) {
            e.printStackTrace();
            return new byte[0];
        }
    }
    private byte[] addPageNumbers(byte[] pdfBytes) throws IOException {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfDocument pdf = new PdfDocument(new PdfReader(new ByteArrayInputStream(pdfBytes)), new PdfWriter(out));
            PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);

            int totalPages = pdf.getNumberOfPages();
            for (int i = 1; i <= totalPages; i++) {
                PdfPage page = pdf.getPage(i);
                if (page != null) {
                    PdfCanvas canvas = new PdfCanvas(page);
                    canvas.beginText()
                            .setFontAndSize(font, 7)
                            .moveText(300, 20)
                            .showText(String.valueOf(i))
                            .endText()
                            .release();
                }
            }

            pdf.close();
            return out.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
            return pdfBytes;
        }
    }


    private Cell createStyledCell(String content, Color bgColor) {
        return new Cell().add(new Paragraph(content == null ? "" : content).setFontSize(4).setTextAlignment(TextAlignment.CENTER))
                .setBackgroundColor(bgColor).setPadding(3);
    }

    public ResponseEntity<?> countAlert(){
        int count =repository.calAlertCount();
        JSONObject jsonObject= new JSONObject();
        jsonObject.put("total_transaction_alert",count);
        return new ResponseEntity<>(jsonObject,HttpStatus.OK);
    }

    //email
    @Value("${spring.mail.username}")
    private String fromEmail;
    @Scheduled(cron = "0 19 * * * *" )//daily 7 pm

    public ResponseEntity<?> mail(String email1, String email2) {
        try {
            Long Transaction = transactionRepo.countTransaction();
            Long branch_code = branchRepo.countBranch();
            Long user_alert = alertRepo.countTransactionAlert();
            Long alert_found = alertRepo.countAlertFound();
            Long alert_open = alertRepo.countAlertOpen();
            Long alert_close = alertRepo.countAlertClose();

            String body = "Dear Manager and Admin,\n";
            body += "Here is the manually triggered summary:\n\n";
            body += "No Of Transactions: " + Transaction + "\n";
            body += "No Of Branches: " + branch_code + "\n";
            body += "Transaction Alerts: " + user_alert + "\n";
            body += "No Of Alerts Found: " + alert_found + "\n";
            body += "No Of Alerts Opened: " + alert_open + "\n";
            body += "No Of Alerts Closed: " + alert_close + "\n\n";

            sendEmail(email1, email2, "Manual Trigger Summary", body);

            JSONObject response = new JSONObject();
            response.put("message","email sends successfully");
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            JSONObject errorJson = new JSONObject();
            errorJson.put("error", "Failed to send email: " + e.getMessage());
            return new ResponseEntity<>(errorJson, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public void sendEmail(String toEmail, String ccEmail, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setCc(ccEmail);
            message.setSubject(subject);
            message.setText(body);
            javaMailSender.send(message);
            log.info("Email sent successfully...");
        } catch (Exception e) {
            log.error("Error sending email: ", e);
        }
    }
}
