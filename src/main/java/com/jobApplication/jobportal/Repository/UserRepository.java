package com.jobApplication.jobportal.Repository;


import com.jobApplication.jobportal.Entity.user;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<user, Long> {
    Optional<user> findByEmail(String email);
}