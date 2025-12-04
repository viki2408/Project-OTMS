package com.example.OTMS_Backend.Admin.Repository;

import com.example.OTMS_Backend.AlertSystem.Entity.AlertSystemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlertSystemRepository  extends JpaRepository<AlertSystemEntity,Long> {
    Optional<AlertSystemEntity> findByAccountNumber(Long accountNumber);
}
