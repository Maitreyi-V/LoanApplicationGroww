package com.example.LoanApplicationGroww.user.service;


import com.example.LoanApplicationGroww.user.dto.CreateUserReqDto;
import com.example.LoanApplicationGroww.user.dto.UserRespDto;
import com.example.LoanApplicationGroww.user.entity.User;
import com.example.LoanApplicationGroww.user.exception.DuplicateEmailException;
import com.example.LoanApplicationGroww.user.exception.UserNotFoundException;
import com.example.LoanApplicationGroww.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    // CREATE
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

    // READ
    public UserRespDto getUser(Long id){
        User userResp= userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(()-> new UserNotFoundException("User not found: " + id));
        return mapToDto(userResp);

    }

    //UPDATE
    public UserRespDto updateUser(CreateUserReqDto reqDto , Long id){
        User user = userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(()->new UserNotFoundException("User not found "+ id));
        // handling duplidate email
        userRepository.findByEmail(reqDto.getEmail())
                .filter(u-> !u.getId().equals(id)) // Keeping only if its id is not the id im updating
                .ifPresent(u-> { throw new DuplicateEmailException("This email already exists" + u.getEmail());});

        user.setName(reqDto.getName());
        user.setEmail(reqDto.getEmail());
        return mapToDto(userRepository.save(user));
    }

    //DELETE(soft delete)
    public void deleteUser(Long id){
        User user= userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(()-> new UserNotFoundException("User is not found: "+id));
        user.setDeleted(true);
        user.setEmail("deleted_"+user.getId()+"_"+user.getEmail());   // bcs the email field is always unique...
        userRepository.save(user);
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
