package com.example.LoanApplicationGroww.common.exception;

import com.example.LoanApplicationGroww.common.dto.ErrorResponseDto;
import com.example.LoanApplicationGroww.loanApplication.exception.LoanNotFoundException;
import com.example.LoanApplicationGroww.loanApplication.exception.UserNotFoundException;
import com.example.LoanApplicationGroww.loanApplication.exception.UserServiceUnavailableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalErrorHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFound(UserNotFoundException ex){
        ErrorResponseDto errorResponseDto= new ErrorResponseDto( LocalDateTime.now(), 404, "Not Found", ex.getMessage());
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }


    // for @Valid - when it fails
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidityErrors(MethodArgumentNotValidException ex){

        // excetion holding a list of what failed (filed name- message)
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponseDto errorResponseDto= new ErrorResponseDto(
                LocalDateTime.now(), 400, "Bad Request", message
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }

    // for any other errors I didnt plan for - like Db outage or null ptr
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericExceptions(Exception ex){
        ErrorResponseDto errorResponseDto= new ErrorResponseDto(
                LocalDateTime.now(), 500, "Internal server error","Something went wrong"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponseDto);
    }

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleLoanNotFoundException(LoanNotFoundException ex){
        ErrorResponseDto errorResponseDto= new ErrorResponseDto(LocalDateTime.now(),404,"Not Found", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto);
    }

    @ExceptionHandler(UserServiceUnavailableException.class)
    public ResponseEntity<ErrorResponseDto> handleUserServiceUnavailableException(UserServiceUnavailableException ex){
        ErrorResponseDto errorResponseDto= new ErrorResponseDto(LocalDateTime.now(),503,"Service Unavailable",ex.getMessage());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(errorResponseDto);

    }


}
