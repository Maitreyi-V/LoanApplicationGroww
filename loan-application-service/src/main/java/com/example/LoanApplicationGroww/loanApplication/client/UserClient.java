package com.example.LoanApplicationGroww.loanApplication.client;

import com.example.LoanApplicationGroww.loanApplication.exception.UserNotFoundException;
import com.example.LoanApplicationGroww.loanApplication.exception.UserServiceUnavailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.awt.*;

@Component
public class UserClient {
    private final RestClient restClient;

    public UserClient(RestClient.Builder builder, @Value("${user-service.base-url}") String baseUrl){
        this.restClient=builder.baseUrl(baseUrl).build(); // restclient will now dial up http://localhost:8081 always
    }

    public UserResponse getUser(Long id){
        try{
            return restClient.get()
                    .uri("/api/users/{id}",id)
                    .retrieve() // calls the get req and waits for the response
                    .body(UserResponse.class); // turns the JSON answer into a UserResponse object
        }catch(HttpClientErrorException.NotFound ex){
            throw  new UserNotFoundException("User not found with the id : "+id);
        }catch(ResourceAccessException ex){
            throw new UserServiceUnavailableException("User service is unavailable, please try again later");
        }
    }

}
