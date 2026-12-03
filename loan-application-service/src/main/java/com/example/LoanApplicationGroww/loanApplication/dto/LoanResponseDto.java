package com.example.LoanApplicationGroww.loanApplication.dto;

import com.example.LoanApplicationGroww.loanApplication.entity.LoanStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class LoanResponseDto {

    private Long id;
    private Long userId;
    private BigDecimal amount;
    private Integer tenureMonths;
    private LoanStatus status;
    private LocalDateTime createdAt;
    private BigDecimal monthlyIncome;
}
