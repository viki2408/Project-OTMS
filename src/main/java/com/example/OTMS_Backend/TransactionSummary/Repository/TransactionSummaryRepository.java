package com.example.OTMS_Backend.TransactionSummary.Repository;

import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionSummaryRepository extends JpaRepository<TransactionSummaryEntity, Long> {
    @Query(nativeQuery = true,value="Select count(*) from Transaction_Summary")
    long countTransaction();

    List<TransactionSummaryEntity> findByCreditAmountGreaterThanAndStatusOrDebitAmountGreaterThanAndStatus(
            BigDecimal creditAmount, String creditStatus, BigDecimal debitAmount, String debitStatus
    );
}