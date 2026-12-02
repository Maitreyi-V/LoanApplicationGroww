package com.example.LoanApplicationGroww.loanapplication.dto;

import com.example.LoanApplicationGroww.loanapplication.entity.LoanStatus;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.LongStream;

@Data
@NoArgsConstructor
public class LoanResponseDto {

    private Long id;
    private Long userId;
    private BigDecimal amount;
    private Integer tenureMonths;
    private LoanStatus status;
    private LocalDateTime createdAt;
}
