package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)

public
class UserTest {

    @InjectMocks
    private User user;

    @BeforeEach
    public void setUp() {
        user = new User();
    }

    @Test
    public void shouldGetAndSetId() {
        user.setId(1L);

        assertThat(user.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetPoll() {
        user.setUsername("Test User");

        assertThat(user.getUsername()).isEqualTo("Test User");
    }

    @Test
    public void shouldGetAndSetName() {
        user.setName("Test User");

        assertThat(user.getName()).isEqualTo("Test User");
    }

    @Test
    public void shouldGetAndSetEmail() {
        user.setEmail("test@test.com");

        assertThat(user.getEmail()).isEqualTo("test@test.com");
    }

    @Test
    public void shouldGetAndSetPassword() {
        user.setPassword("testP@ssw0rd1");

        assertThat(user.getPassword()).isEqualTo("testP@ssw0rd1");
    }
}