package com.SpringSecurity.SpringSecurity.repo;

import com.SpringSecurity.SpringSecurity.entity.UserInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Component
@Repository
public interface UserInfoRepo extends JpaRepository<UserInfoEntity,Long> {

    Optional<UserInfoEntity> findByEmailId(String emailId);
}
