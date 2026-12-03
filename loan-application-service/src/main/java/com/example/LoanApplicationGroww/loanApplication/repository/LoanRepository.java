package com.example.LoanApplicationGroww.loanApplication.repository;

import com.example.LoanApplicationGroww.loanApplication.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan,Long> {

}
