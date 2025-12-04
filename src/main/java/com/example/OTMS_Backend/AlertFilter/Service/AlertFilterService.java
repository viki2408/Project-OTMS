    package com.example.OTMS_Backend.AlertFilter.Service;

    import com.example.OTMS_Backend.Admin.Entity.AdminEntity;
    //import com.example.OTMS_Backend.Admin.Repository.AdminRepository;
    import com.example.OTMS_Backend.Admin.Repository.AdminRepository;
    import com.example.OTMS_Backend.AlertFilter.Entity.AlertFilterEntity;
    import com.example.OTMS_Backend.AlertFilter.Repository.AlertFilterRepository;
    import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
    import com.example.OTMS_Backend.TransactionSummary.Repository.TransactionSummaryRepository;
    import org.json.simple.JSONObject;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import java.math.BigDecimal;
    import java.util.List;
    import java.util.Optional;

    @Service
    public class AlertFilterService {
        @Autowired
        public AlertFilterRepository repository;

        @Autowired
        public TransactionSummaryRepository ts_repo;

        @Autowired
        public AdminRepository admin_repo;

    //    @Autowired
    //    public AdminRepository adminsRepository;

        public ResponseEntity<?> totalCount(){
            int count=repository.totalCount();
            JSONObject jsonObject=new JSONObject();
            jsonObject.put("Total_Alert_Count",count);
            return new ResponseEntity<>(jsonObject, HttpStatus.OK);
        }

        public ResponseEntity<?> openAlert(){
            int open=repository.openAlertCount();
            JSONObject jsonObject=new JSONObject();
            jsonObject.put("Open_Alert_Count",open);


            return new ResponseEntity<>(jsonObject, HttpStatus.OK);
        }

        public ResponseEntity<?> closeAlert(){
            int close=repository.closeAlertCount();
            JSONObject jsonObject=new JSONObject();
            jsonObject.put("Close_Alert_Count",close);
            return new ResponseEntity<>(jsonObject, HttpStatus.OK);
        }

        //alert process
        @Transactional
        public void AlertProcess() {
            List<TransactionSummaryEntity> potentialAlerts = ts_repo.findAll();
            System.out.println("Number of potential alerts found: " + potentialAlerts.size());

            for (TransactionSummaryEntity summaryEntity : potentialAlerts) {
                BigDecimal amount = BigDecimal.ZERO;
                boolean amountExceedsThreshold = false;

                if (summaryEntity.getCreditAmount() != null && summaryEntity.getCreditAmount().compareTo(BigDecimal.ZERO) > 0) {
                    amount = summaryEntity.getCreditAmount();
                    amountExceedsThreshold = amount.compareTo(BigDecimal.valueOf(50000)) > 0;
                } else if (summaryEntity.getDebitAmount() != null && summaryEntity.getDebitAmount().compareTo(BigDecimal.ZERO) > 0) {
                    amount = summaryEntity.getDebitAmount();
                    amountExceedsThreshold = amount.compareTo(BigDecimal.valueOf(50000)) > 0;
                }
                System.out.println("Transaction Amount: " + amount + ", Status: " + summaryEntity.getStatus() + ", Ref Number: " + summaryEntity.getReferenceNumber());

                if (amountExceedsThreshold && "Review".equals(summaryEntity.getStatus())) {
                    System.out.println("Alert condition met for Reference Number: " + summaryEntity.getReferenceNumber());
                    Optional<AlertFilterEntity> existingAlert = repository.findByReferenceNumber(summaryEntity.getReferenceNumber());

                    if (existingAlert.isEmpty()) {
                        AlertFilterEntity newAlert = new AlertFilterEntity();
                        try {
    //                        newAlert.setUserId(Integer.parseInt(summaryEntity.getUserId()));
                            newAlert.setUserId(summaryEntity.getUserId());
                        } catch (NumberFormatException e) {
                            System.err.println("Could not parse userId: " + summaryEntity.getUserId() + ". Skipping alert.");
                            continue;
                        }
                        newAlert.setUsername(summaryEntity.getUsername());
                        newAlert.setReferenceNumber(summaryEntity.getReferenceNumber());
                        newAlert.setAlertProcess(String.valueOf(summaryEntity.getReferenceNumber()));

                        System.out.println("About to save alert with data:");
                        System.out.println("  User ID: " + newAlert.getUserId());
                        System.out.println("  User Name: " + newAlert.getUsername());
                        System.out.println("  Reference Number: " + newAlert.getReferenceNumber());
                        System.out.println("  Alert Process: " + newAlert.getAlertProcess());

                        try {
                            AlertFilterEntity savedAlert = repository.save(newAlert);
    //                        System.out.println("Alert saved successfully.  Saved alert ID: " + savedAlert.getId());
                            System.out.println("Alert saved successfully.");
                        } catch (Exception e) {
                            System.err.println("Exception occurred while saving alert: " + e.getMessage());
                            e.printStackTrace();
                        }
                        System.out.println("Alert generated for Reference Number: " + summaryEntity.getReferenceNumber());
                    } else {
                        System.out.println("Alert already exists for Reference Number: " + summaryEntity.getReferenceNumber());
                    }
                } else {
                    System.out.println("Alert condition not met for Reference Number: " + summaryEntity.getReferenceNumber());
                }
            }
            System.out.println("Alert generation process completed.");
        }

        @Transactional
        public void alertOpen() {
            List<TransactionSummaryEntity> potentialAlerts = ts_repo.findAll();
            System.out.println("Number of potential alerts found: " + potentialAlerts.size());

            for (TransactionSummaryEntity summaryEntity : potentialAlerts) {
                BigDecimal amount = BigDecimal.ZERO;
                boolean amountExceedsThreshold = false;

                if (summaryEntity.getCreditAmount() != null && summaryEntity.getCreditAmount().compareTo(BigDecimal.ZERO) > 0) {
                    amount = summaryEntity.getCreditAmount();
                    amountExceedsThreshold = amount.compareTo(BigDecimal.valueOf(50000)) > 0;
                } else if (summaryEntity.getDebitAmount() != null && summaryEntity.getDebitAmount().compareTo(BigDecimal.ZERO) > 0) {
                    amount = summaryEntity.getDebitAmount();
                    amountExceedsThreshold = amount.compareTo(BigDecimal.valueOf(50000)) > 0;
                }
                System.out.println("Transaction Amount: " + amount + ", Status: " + summaryEntity.getStatus() + ", Ref Number: " + summaryEntity.getReferenceNumber());

                if (amountExceedsThreshold && "Review".equals(summaryEntity.getStatus())) {
                    System.out.println("Alert condition met for Reference Number: " + summaryEntity.getReferenceNumber());
                    Optional<AlertFilterEntity> existingAlert = repository.findByReferenceNumber(summaryEntity.getReferenceNumber());

                    if (existingAlert.isEmpty()) {
                        AlertFilterEntity newAlert = new AlertFilterEntity();
                        try {
    //                        newAlert.setUserId(Integer.parseInt(summaryEntity.getUserId()));
                            newAlert.setUserId(summaryEntity.getUserId());
                        } catch (NumberFormatException e) {
                            System.err.println("Could not parse userId: " + summaryEntity.getUserId() + ". Skipping alert.");
                            continue;
                        }
                        newAlert.setUsername(summaryEntity.getUsername());
                        newAlert.setReferenceNumber(summaryEntity.getReferenceNumber());
                        newAlert.setAlertOpen(String.valueOf(summaryEntity.getReferenceNumber()));

                        System.out.println("About to save alert with data:");
                        System.out.println("  User ID: " + newAlert.getUserId());
                        System.out.println("  User Name: " + newAlert.getUsername());
                        System.out.println("  Reference Number: " + newAlert.getReferenceNumber());
                        System.out.println("  Alert Open: " + newAlert.getAlertOpen());

                        try {
                            AlertFilterEntity savedAlert = repository.save(newAlert);
    //                        System.out.println("Alert saved successfully.  Saved alert ID: " + savedAlert.getId());
                            System.out.println("Alert saved successfully.");
                        } catch (Exception e) {
                            System.err.println("Exception occurred while saving alert: " + e.getMessage());
                            e.printStackTrace();
                        }
                        System.out.println("Alert generated for Reference Number: " + summaryEntity.getReferenceNumber());
                    } else {
                        System.out.println("Alert already exists for Reference Number: " + summaryEntity.getReferenceNumber());
                    }
                } else {
                    System.out.println("Alert condition not met for Reference Number: " + summaryEntity.getReferenceNumber());
                }
            }
            System.out.println("Alert generation process completed.");
        }

        @Transactional
        public void alertClose() {
            List<TransactionSummaryEntity> transactions = ts_repo.findAll();
            for (TransactionSummaryEntity summary : transactions) {
                BigDecimal credit = summary.getCreditAmount() != null ? summary.getCreditAmount() : BigDecimal.ZERO;
                BigDecimal debit = summary.getDebitAmount() != null ? summary.getDebitAmount() : BigDecimal.ZERO;
                boolean thresholdMet = (credit.compareTo(BigDecimal.valueOf(50000)) > 0 || debit.compareTo(BigDecimal.valueOf(50000)) > 0);

                if (thresholdMet && "Review".equalsIgnoreCase(summary.getStatus())) {
                    try {
    //                    int userId = Integer.parseInt(summary.getUserId());
                        int userId = summary.getUserId();
                        Optional<AdminEntity> adminOpt = admin_repo.findByUserId(userId);

                        if (adminOpt.isPresent() && "Verified".equalsIgnoreCase(String.valueOf(adminOpt.get().getPanVerificationStatus()))) {
                            Optional<AlertFilterEntity> alertOpt = repository.findByReferenceNumber(summary.getReferenceNumber());
                            if (alertOpt.isPresent()) {
                                AlertFilterEntity alert = alertOpt.get();
                                alert.setAlertClose(String.valueOf(summary.getReferenceNumber()));
                                repository.save(alert);
                                System.out.println("Alert close set for ref: " + summary.getReferenceNumber());
                            } else {
                                System.out.println("No alert_process found for ref: " + summary.getReferenceNumber());
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid user_id: " + summary.getUserId());
                    }
                }
            }
            System.out.println("Alert Close generation completed.");
        }

        public ResponseEntity<?> filter() {
            JSONObject response = new JSONObject();
            response.put("message", "Alert is triggered successfully.");
            return ResponseEntity.ok(response);
        }
    }
