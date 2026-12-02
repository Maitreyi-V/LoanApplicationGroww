package com.example.LoanApplicationGroww.loanapplication.repository;

import com.example.LoanApplicationGroww.loanapplication.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan,Long> {

}
