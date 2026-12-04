package com.example.LoanApplicationGroww.loanApplication.exception;

import com.example.LoanApplicationGroww.loanApplication.client.UserResponse;

public class UserServiceUnavailableException extends RuntimeException{
    public UserServiceUnavailableException(String msg){
        super(msg);
    }
}
