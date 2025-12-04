package com.example.OTMS_Backend.AlertSystem.Repository;

import com.example.OTMS_Backend.AlertSystem.Entity.AlertSystemEntity;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AlertSystemRepository1 extends JpaRepository<AlertSystemEntity, Long > {
    @Query("SELECT a.accountNumber, a.referenceNumber, a.username, a.status FROM AlertSystemEntity a")
    List<Object[]> getAlertsData();

    @Query("SELECT t FROM TransactionSummaryEntity t WHERE t.ReferenceNumber = :referenceNumber")
    TransactionSummaryEntity findByReferenceNumber(@Param("referenceNumber") Long ReferenceNumber);
}
