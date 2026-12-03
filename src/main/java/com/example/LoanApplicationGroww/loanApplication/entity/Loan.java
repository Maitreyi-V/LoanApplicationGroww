package com.example.LoanApplicationGroww.loanApplication.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_application")
@Getter
@Setter
@NoArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;


    @Column(nullable = false, precision = 15,scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private int tenureMonths;

    @Enumerated(EnumType.STRING) //saved as text not as a number.
    @Column(nullable = false)
    private LoanStatus status;

    private LocalDateTime createdAt;

    @Column(nullable = false , precision = 15,scale = 2)
    private BigDecimal monthlyIncome;



    @PrePersist
    void onCreate(){
        createdAt= LocalDateTime.now();
        if(status==null){
            status=LoanStatus.PENDING;
        }
    }
}
