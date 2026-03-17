package com.example.payments.service;

import com.example.payments.dto.UserDTO;
import com.example.payments.model.User;
import com.example.payments.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO saveUser(UserDTO dataUser){

        User user = new User();
        user.setName(dataUser.name());
        user.setBalance(dataUser.balance());


        User saved = userRepository.save(user);
        UserDTO userDTO = new UserDTO(saved.getId(), saved.getName(), saved.getBalance());

        return userDTO;


    }

    public List<UserDTO> listAll(){
        List<User> list = userRepository.findAll();
        List<UserDTO> listFinal = list.stream().map(user -> new UserDTO(user.getId(),user.getName(),user.getBalance())).collect(Collectors.toList());
        return listFinal;
    }


}
