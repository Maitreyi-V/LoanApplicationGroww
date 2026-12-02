package com.example.LoanApplicationGroww.loanapplication.service;

import com.example.LoanApplicationGroww.loanapplication.dto.CreateLoanDto;
import com.example.LoanApplicationGroww.loanapplication.dto.LoanResponseDto;
import com.example.LoanApplicationGroww.loanapplication.entity.Loan;
import com.example.LoanApplicationGroww.loanapplication.exception.LoanNotFoundException;
import com.example.LoanApplicationGroww.loanapplication.repository.LoanRepository;
import com.example.LoanApplicationGroww.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserService userService;

    public LoanService(LoanRepository loanRepository, UserService userService){
        this.loanRepository=loanRepository;
        this.userService=userService;
    }

    public LoanResponseDto createLoan(CreateLoanDto loanReq){
            userService.getUser(loanReq.getUserId()); // throws error if its missing ...so cannot continue
            Loan loan= mapToEntity(loanReq);
            return mapToDto(loanRepository.save(loan));
    }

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
        return loanResponseDto;
    }

}
