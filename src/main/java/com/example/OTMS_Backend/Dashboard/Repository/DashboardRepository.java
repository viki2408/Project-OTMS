package com.example.OTMS_Backend.Dashboard.Repository;

//import com.example.OTMS_Backend.Dashboard.Entity.DashboardEntity;
import com.example.OTMS_Backend.Dashboard.Entity.BranchCount;
import com.example.OTMS_Backend.Dashboard.Entity.DashboardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigInteger;

public interface DashboardRepository extends JpaRepository<DashboardEntity, BigInteger> {

    @Query(nativeQuery = true,value = "select count(*) from data_field")
    int calTransCount();

    @Query(nativeQuery = true, value = "select count(*) from data_field where  Credit_Amount >50000 or  Debit_Amount >50000")
    int calAlertCount();
}
