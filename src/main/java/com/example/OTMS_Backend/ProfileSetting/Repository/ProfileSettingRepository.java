package com.example.OTMS_Backend.ProfileSetting.Repository;

import com.example.OTMS_Backend.ProfileSetting.Entity.ProfileSettingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProfileSettingRepository extends JpaRepository<ProfileSettingEntity, String>{

    @Query(nativeQuery = true,value = "select * from profile_setting where username=?")
    //@Query(nativeQuery = true,value = "select phone_number,role_id,mail_id,date_of_joining,date_of_retirement,user_role,username from profile_setting where username=?")
    List findNameData(String name);
//    @Query(nativeQuery = true,value = "select phone_number,role_id,mail_id,date_of_joining,date_of_retirement,user_role,username from profile_setting where username=?1")
//    List<Object[]> findNameData(String name);

    //get profile
    Optional<ProfileSettingEntity> findByUsername(String username);


}
