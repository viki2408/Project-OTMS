package com.example.OTMS_Backend.TransactionSummary.Repository;
import com.example.OTMS_Backend.TransactionSummary.Entity.TransactionSummaryEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TSRepository extends JpaRepository<TransactionSummaryEntity, Integer> {
    @Override
    public List<TransactionSummaryEntity> findAll();
    @Modifying
    @Transactional
    @Query("UPDATE TransactionSummaryEntity SET status = 'processing' WHERE ReferenceNumber = :ReferenceNumber AND status = '-'")
    public int updateStatusToProcessing(@Param("ReferenceNumber") long ReferenceNumber);


}
