package com.example.LoanApplicationGroww.user.controller;


import com.example.LoanApplicationGroww.user.dto.CreateUserReqDto;
import com.example.LoanApplicationGroww.user.dto.UserRespDto;
import com.example.LoanApplicationGroww.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRespDto> getUser(@PathVariable Long id){
        UserRespDto userResp=userService.getUser(id);
        return ResponseEntity.ok(userResp);
    }

    @PostMapping
    public ResponseEntity<UserRespDto> createUser( @Valid @RequestBody CreateUserReqDto user){
       UserRespDto userResp= userService.createUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(userResp);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserRespDto> updateUser( @Valid @RequestBody CreateUserReqDto user , @PathVariable Long id){
        UserRespDto userRespDto= userService.updateUser(user,id);
        return ResponseEntity.ok(userRespDto);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
