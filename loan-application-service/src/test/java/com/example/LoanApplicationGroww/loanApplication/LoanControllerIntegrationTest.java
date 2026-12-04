package com.example.LoanApplicationGroww.loanApplication;

import com.example.LoanApplicationGroww.loanApplication.client.UserClient;
import com.example.LoanApplicationGroww.loanApplication.client.UserResponse;
import com.example.LoanApplicationGroww.loanApplication.exception.UserNotFoundException;
import com.example.LoanApplicationGroww.loanApplication.exception.UserServiceUnavailableException;
import jakarta.transaction.Transactional;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class LoanControllerIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean // gives me fake UserClient
    UserClient userClient;



    @Test
    void createLoan_withinRules_returnsApproved() throws Exception{
        when(userClient.getUser(1L)).thenReturn(new UserResponse());

        mockMvc.perform(post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loanBody(1L,240000,12,40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("APPROVED"));
    }

    @Test
    void createLoan_paymentTooHigh_returnsRejected() throws Exception {
        when(userClient.getUser(1L)).thenReturn(new UserResponse());

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(1L, 240000, 6, 40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("REJECTED"));
    }

    @Test
    void createLoan_amountTooSmall_returnsRejected() throws Exception {
        when(userClient.getUser(1L)).thenReturn(new UserResponse());

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(1L, 5000, 12, 40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("REJECTED"));
    }

    @Test
    void createLoan_userNotFound_returns404() throws Exception {
        when(userClient.getUser(999999L))
                .thenThrow(new UserNotFoundException("User not found"));
        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(999999L, 240000, 12, 40000)))
                .andExpect(status().isNotFound());
    }

    @Test
    void createLoan_missingIncome_returns400() throws Exception {
        when(userClient.getUser(1L)).thenReturn(new UserResponse());
        String body = """
            { "userId": %d, "amount": 240000, "tenureMonths": 12 }
            """.formatted(1L);

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getLoan_notFound_returns404() throws Exception {
        mockMvc.perform(get("/api/loans/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createLoan_userServiceDown_returns503() throws Exception {
        when(userClient.getUser(1L))
                .thenThrow(new UserServiceUnavailableException("User service is unavailable, please try again later"));

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(1L, 240000, 12, 40000)))
                .andExpect(status().isServiceUnavailable());
    }


    // private methods

    private String loanBody(Long userId, int amount, int tenure, int income){
        return """
            { "userId": %d, "amount": %d, "tenureMonths": %d, "monthlyIncome": %d }
            """.formatted(userId, amount, tenure, income);
    }
}
