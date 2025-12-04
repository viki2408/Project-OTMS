package com.example.OTMS_Backend.AuditReport.Repository;
import com.example.OTMS_Backend.AuditReport.Entity.AuditReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;

import java.util.List;
public interface AuditReportRepository extends JpaRepository<AuditReportEntity, Long> {
    @Query("SELECT a FROM AuditReportEntity a ORDER BY a.login_date DESC, a.login_time DESC")
    List<AuditReportEntity> findAllOrdered();

    // For pagination support
    @Query("SELECT a FROM AuditReportEntity a ORDER BY a.login_date DESC, a.login_time DESC")
    Page<AuditReportEntity> findAllOrderedPaged(Pageable pageable);

    @Query("SELECT COUNT(a) FROM AuditReportEntity a WHERE a.username = :username")
    long countByUsername(String username);

    @Query("select distinct a.username from AuditReportEntity a")
    List<String> findAllUsernames();
}
