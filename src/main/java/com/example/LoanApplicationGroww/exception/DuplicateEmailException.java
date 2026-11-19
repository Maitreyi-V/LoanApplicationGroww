package com.example.LoanApplicationGroww.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String message){
        super(message);
    }
}
