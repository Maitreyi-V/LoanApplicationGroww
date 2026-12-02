package com.example.LoanApplicationGroww.loanapplication.exception;

public class LoanNotFoundException extends RuntimeException {
    public LoanNotFoundException(String msg){
        super(msg);
    }
}
