package com.example.LoanApplicationGroww.loanApplication;

import com.example.LoanApplicationGroww.user.entity.User;
import com.example.LoanApplicationGroww.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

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

    @Autowired
    UserRepository userRepository;


    @Test
    void createLoan_withinRules_returnsApproved() throws Exception{
        User user= saveUser();

        mockMvc.perform(post("/api/loans")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loanBody(user.getId(),240000,12,40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("APPROVED"));
    }

    @Test
    void createLoan_paymentTooHigh_returnsRejected() throws Exception {
        User user = saveUser();

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(user.getId(), 240000, 6, 40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("REJECTED"));
    }

    @Test
    void createLoan_amountTooSmall_returnsRejected() throws Exception {
        User user = saveUser();

        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(user.getId(), 5000, 12, 40000)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("REJECTED"));
    }

    @Test
    void createLoan_userNotFound_returns404() throws Exception {
        mockMvc.perform(post("/api/loans")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loanBody(999999L, 240000, 12, 40000)))
                .andExpect(status().isNotFound());
    }

    @Test
    void createLoan_missingIncome_returns400() throws Exception {
        User user = saveUser();
        String body = """
            { "userId": %d, "amount": 240000, "tenureMonths": 12 }
            """.formatted(user.getId());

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


    // private methods
    private User saveUser(){
        User user= new User();
        user.setName("Ravi");
        user.setEmail("ravi@gmail.com");
        return userRepository.save(user);

    }

    private String loanBody(Long userId, int amount, int tenure, int income){
        return """
            { "userId": %d, "amount": %d, "tenureMonths": %d, "monthlyIncome": %d }
            """.formatted(userId, amount, tenure, income);
    }
}
