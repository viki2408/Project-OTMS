package com.example.OTMS_Backend.Login.Repository;

import com.example.OTMS_Backend.Login.Entity.LoginEntity;
import com.example.OTMS_Backend.Login.Service.LoginService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<LoginEntity, Integer> {
    Optional<LoginEntity> findByUsername(String username);

}