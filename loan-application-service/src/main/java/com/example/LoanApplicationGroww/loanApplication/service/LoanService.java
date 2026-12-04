package com.example.LoanApplicationGroww.loanApplication.service;


import com.example.LoanApplicationGroww.loanApplication.client.UserClient;
import com.example.LoanApplicationGroww.loanApplication.dto.CreateLoanDto;
import com.example.LoanApplicationGroww.loanApplication.dto.LoanResponseDto;
import com.example.LoanApplicationGroww.loanApplication.entity.Loan;
import com.example.LoanApplicationGroww.loanApplication.entity.LoanStatus;
import com.example.LoanApplicationGroww.loanApplication.exception.LoanNotFoundException;
import com.example.LoanApplicationGroww.loanApplication.repository.LoanRepository;
import org.springframework.stereotype.Service;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserClient userClient;
    private final LoanApprovalService loanApprovalService;

    public LoanService(LoanRepository loanRepository, UserClient userClient, LoanApprovalService loanApprovalService){
        this.loanRepository=loanRepository;
        this.userClient= userClient;
        this.loanApprovalService=loanApprovalService;
    }

    // CREATE
    public LoanResponseDto createLoan(CreateLoanDto loanReq){
            userClient.getUser(loanReq.getUserId()); // throws error if its missing ...so cannot continue
            Loan loan= mapToEntity(loanReq);
            LoanStatus status= loanApprovalService.decide(loan.getAmount(),loan.getTenureMonths(),loan.getMonthlyIncome());
            loan.setStatus(status);
            return mapToDto(loanRepository.save(loan));
    }


    //READ
    public LoanResponseDto getLoan(Long id){
        Loan loan=loanRepository.findById(id)
                .orElseThrow(()->new LoanNotFoundException("Loan Not found with id: "+id));
        return mapToDto(loan);
    }






    // private methods
    private Loan mapToEntity(CreateLoanDto createLoanDto){
        Loan loan = new Loan();
        loan.setAmount(createLoanDto.getAmount());
        loan.setTenureMonths(createLoanDto.getTenureMonths());
        loan.setUserId(createLoanDto.getUserId());
        loan.setMonthlyIncome(createLoanDto.getMonthlyIncome());
        return loan;
    }

    private LoanResponseDto mapToDto(Loan loan){
        LoanResponseDto loanResponseDto= new LoanResponseDto();
        loanResponseDto.setAmount(loan.getAmount());
        loanResponseDto.setCreatedAt(loan.getCreatedAt());
        loanResponseDto.setUserId(loan.getUserId());
        loanResponseDto.setId(loan.getId());
        loanResponseDto.setStatus(loan.getStatus());
        loanResponseDto.setTenureMonths(loan.getTenureMonths());
        loanResponseDto.setMonthlyIncome(loan.getMonthlyIncome());
        return loanResponseDto;
    }

}
