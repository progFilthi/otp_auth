package com.optauth.otpauth.repository;

import com.optauth.otpauth.model.User;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveUser(){

        //Arrange
      User user =  User.builder()
                .email("example@email.com")
              .build();

        //Act
      User savedUser = userRepository.save(user);

      //Assert
        Assertions.assertThat(savedUser.getId()).isNotNull();
        Assertions.assertThat(savedUser.getCreatedAt()).isNotNull();
        Assertions.assertThat(savedUser.getUpdatedAt()).isNotNull();
        Assertions.assertThat(savedUser.getEmail()).isEqualTo("example@email.com");



    }
}
