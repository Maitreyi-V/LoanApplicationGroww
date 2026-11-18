package com.example.LoanApplicationGroww.repository;

import com.example.LoanApplicationGroww.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
        boolean existsByEmail(String email);
}
