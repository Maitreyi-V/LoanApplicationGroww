package com.example.LoanApplicationGroww.dto;

public class CreateUserReqDto {
    private String name;
    private String email;

    public CreateUserReqDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
