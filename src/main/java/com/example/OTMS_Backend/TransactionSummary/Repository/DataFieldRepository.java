package com.example.OTMS_Backend.TransactionSummary.Repository;

import com.example.OTMS_Backend.TransactionSummary.Entity.DataField;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataFieldRepository extends JpaRepository<DataField, Long> {
    // You can add custom queries here if needed
}