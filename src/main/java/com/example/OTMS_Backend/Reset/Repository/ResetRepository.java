package com.example.OTMS_Backend.Reset.Repository;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResetRepository extends JpaRepository<LoginEntity, Integer> {
}
