package com.example.OTMS_Backend.Dashboard.Repository;

import com.example.OTMS_Backend.Dashboard.Entity.BranchCount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BranchRepository  extends JpaRepository<BranchCount,Long> {
    @Query(nativeQuery = true, value = "SELECT COUNT(DISTINCT branch_name) FROM branch")
    int calBranchCount();
}
