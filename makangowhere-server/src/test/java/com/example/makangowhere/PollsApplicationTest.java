package com.example.makangowhere;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.TimeZone;

@ExtendWith(MockitoExtension.class)
public class PollsApplicationTest {

    @Autowired
    private PollsApplication pollsApplication;

    @BeforeEach
    public void setup() {
        pollsApplication = new PollsApplication();
    }

    @Test
    @DisplayName("Test init() method")
    public void testInit() {
        TimeZone expectedTimeZone = TimeZone.getTimeZone("UTC");

        pollsApplication.init();

        assertThat(TimeZone.getDefault()).isEqualTo(expectedTimeZone);
    }
}