package com.example.LoanApplicationGroww.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateUserReqDto {
    @NotBlank
    private String name;

    @NotBlank
    @Email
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
