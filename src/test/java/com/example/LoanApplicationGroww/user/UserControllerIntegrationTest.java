package com.example.LoanApplicationGroww.user;


import com.example.LoanApplicationGroww.user.entity.User;
import com.example.LoanApplicationGroww.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.parallel.Execution;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import javax.print.attribute.standard.Media;
import java.util.concurrent.ExecutionException;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserRepository userRepository;

    @Test
    void createUser_returns201() throws Exception{
        String body="""
                { "name": "Asha", "email": "asha@test.com" }
                """;
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.email").value("asha@test.com"));

    }

    @Test
    void getUser_returns200() throws Exception{
        User saved=saveUser("Ravi","ravi@gmail.com");
        mockMvc.perform(get("/api/users/"+saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ravi"));
    }

    @Test
    void getUser_notFound_returns404() throws Exception{
        mockMvc.perform(get("/api/users/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createUser_duplicateEmail_returns409() throws Exception {
        saveUser("Ravi", "ravi@test.com");
        String body="""
            { "name": "Another Ravi", "email": "ravi@test.com" }
            """;

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isConflict());
    }


    @Test
    void createUser_invalidEmail_returns400() throws Exception{
        String body ="""
            { "name": "Asha", "email": "abc" }
            """;
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isBadRequest());
    }

    // private methods
    private User saveUser(String name, String email){
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        return userRepository.save(user);
    }
}
