package com.example.OTMS_Backend.AlertFilter.Repository;

import com.example.OTMS_Backend.AlertFilter.Entity.AlertFilterEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigInteger;
import java.util.Optional;

public interface AlertFilterRepository extends JpaRepository<AlertFilterEntity,Long> {
    @Query(nativeQuery = true,value = "select count(*) from alert_filter")
    int totalCount();

    @Query(nativeQuery = true,value = "SELECT count(*) FROM alert_filter WHERE alert_open IS NOT NULL AND alert_close IS NULL")
    int openAlertCount();

    @Query(nativeQuery = true,value = "SELECT count(*) FROM alert_filter WHERE alert_close IS NOT NULL")
    int closeAlertCount();

    //email
    @Query(nativeQuery = true,value="Select count(*) from alert_filter")
    long countTransactionAlert();

    @Query(nativeQuery = true,value="select count(alert_process) from alert_filter ")
    long countAlertFound();

    @Query(nativeQuery = true,value="Select count(alert_open)from alert_filter")
    long countAlertOpen();

    @Query(nativeQuery = true,value="Select count(alert_close) from alert_filter")
    long countAlertClose();

    //alert open, close, process
    Optional<AlertFilterEntity> findByReferenceNumber(Long referenceNumber);
}
