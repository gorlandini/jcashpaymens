package com.example.payments;

import com.example.payments.model.User;
import com.example.payments.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void showCreateTwoUsers(){
        User user1 = new User();
        user1.setName("John");
        user1.setBalance(BigDecimal.valueOf(100));
        userRepository.save(user1);

        User user2 = new User();
        user1.setName("Ana");
        user1.setBalance(BigDecimal.valueOf(100));
        userRepository.save(user2);

        userRepository.save(user1);
        userRepository.save(user2);

        var users = userRepository.findAll();

        assertThat(users).hasSize(2);
    }





}
