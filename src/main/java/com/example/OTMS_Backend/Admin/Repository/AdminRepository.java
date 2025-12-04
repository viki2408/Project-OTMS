package com.example.OTMS_Backend.Admin.Repository;

import com.example.OTMS_Backend.Admin.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AdminRepository  extends JpaRepository<AdminEntity, Long>
{
    Optional<AdminEntity> findByAccountNumber(Long accountNumber);

    //alert process
    Optional<AdminEntity> findByUserId(Integer userId);
}
