package com.example.LoanApplicationGroww.loanApplication.exception;

public class LoanNotFoundException extends RuntimeException {
    public LoanNotFoundException(String msg){
        super(msg);
    }
}
