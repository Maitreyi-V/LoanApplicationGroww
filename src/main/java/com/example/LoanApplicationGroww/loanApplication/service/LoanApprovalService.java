package com.example.LoanApplicationGroww.loanApplication.service;


import com.example.LoanApplicationGroww.loanApplication.entity.LoanStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class LoanApprovalService {
    private static final BigDecimal MIN_AMOUNT= new BigDecimal("10000");
    private static final BigDecimal MAX_AMOUNT= new BigDecimal("1000000");
    private static final int MIN_TENURE=6;
    private static final int MAX_TENURE=60;
    private static final BigDecimal MAX_INCOME_SHARE = new BigDecimal("0.5");

    public LoanStatus decide(BigDecimal amount, int tenureMonths,BigDecimal monthlyIncome){
        // rule 1 : amount range
        if(amount.compareTo(MIN_AMOUNT) < 0 || amount.compareTo(MAX_AMOUNT)>0){
            return LoanStatus.REJECTED;
        }

        // rule 2 : tenure range
        if(tenureMonths < MIN_TENURE || tenureMonths > MAX_TENURE){
            return LoanStatus.REJECTED;
        }

        // rule 3: monthly payment <= 50% of the salary amt
        BigDecimal monthlyPayment= amount.divide(BigDecimal.valueOf(tenureMonths), 2 , RoundingMode.HALF_UP);
        BigDecimal maxAllowed=monthlyIncome.multiply(MAX_INCOME_SHARE);
        if(monthlyPayment.compareTo(maxAllowed)>0){
            return LoanStatus.REJECTED;
        }



        // else
        return LoanStatus.APPROVED;
    }
}
