package com.example.LoanApplicationGroww.loanApplication.controller;


import com.example.LoanApplicationGroww.loanApplication.service.LoanService;
import com.example.LoanApplicationGroww.loanApplication.dto.CreateLoanDto;
import com.example.LoanApplicationGroww.loanApplication.dto.LoanResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;
    public LoanController(LoanService loanService){
        this.loanService=loanService;
    }

    @PostMapping
    public ResponseEntity<LoanResponseDto> createLoan(@Valid @RequestBody CreateLoanDto loanReq){
        LoanResponseDto resp= loanService.createLoan(loanReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> getLoan(@PathVariable Long id ){
        LoanResponseDto resp=loanService.getLoan(id);
        return ResponseEntity.ok(resp);

    }
}
