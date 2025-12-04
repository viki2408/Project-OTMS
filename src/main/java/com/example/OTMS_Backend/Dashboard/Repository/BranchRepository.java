package com.example.OTMS_Backend.Dashboard.Repository;

import com.example.OTMS_Backend.AuditReport.Entity.BranchEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BranchRepository  extends JpaRepository<BranchEntity,Long> {
    @Query(nativeQuery = true, value = "SELECT COUNT(DISTINCT branch_name) FROM branch")
    int calBranchCount();

    //email
    @Query(nativeQuery = true, value = "Select count(*) from branch")
    Long countBranch();
}
