package com.example.LoanApplicationGroww.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="users")

@Getter
@Setter
@NoArgsConstructor
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false,unique=true)
    private String email;
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private boolean deleted=false;




    //filled in just before the 1st insert- JPA callback
    @PrePersist
    void onCreate(){
        createdAt=LocalDateTime.now();
    }
}
