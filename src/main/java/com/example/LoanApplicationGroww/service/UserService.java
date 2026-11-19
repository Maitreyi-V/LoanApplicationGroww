package com.example.LoanApplicationGroww.service;


import com.example.LoanApplicationGroww.dto.CreateUserReqDto;
import com.example.LoanApplicationGroww.dto.UserRespDto;
import com.example.LoanApplicationGroww.entity.User;
import com.example.LoanApplicationGroww.exception.DuplicateEmailException;
import com.example.LoanApplicationGroww.exception.UserNotFoundException;
import com.example.LoanApplicationGroww.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public UserRespDto createUser(CreateUserReqDto user){
        User user_mapped = mapToEntity(user);
//       if(userRepository.existsByEmail(user_mapped.getEmail())){
//           throw new RuntimeException("User by the given mail is already existing");
//       }
        userRepository.findByEmail(user_mapped.getEmail())
                .ifPresent(u -> { throw new DuplicateEmailException("Email already exists: " + u.getEmail()); });


        User userResp= userRepository.save(user_mapped);
       return mapToDto(userResp);
    }

    public UserRespDto getUser(Long id){
        User userResp= userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found: " + id));
        return mapToDto(userResp);

    }


    // methods -private

    private UserRespDto mapToDto(User user){
        UserRespDto userRespDto= new UserRespDto();
        userRespDto.setCreatedAt(user.getCreatedAt());
        userRespDto.setEmail(user.getEmail());
        userRespDto.setId(user.getId());
        userRespDto.setName(user.getName());

        return userRespDto;
    }


    private User mapToEntity(CreateUserReqDto userReqDto){
        User user = new User();
        user.setEmail(userReqDto.getEmail());
        user.setName(userReqDto.getName());
        return user;
    }
}
