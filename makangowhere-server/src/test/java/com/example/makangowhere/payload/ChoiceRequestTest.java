package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

public class ChoiceRequestTest {
    @InjectMocks
    private ChoiceRequest choiceRequest;

    @BeforeEach
    public void setup() {
        choiceRequest = new ChoiceRequest();
    }

    @Test
    public void shouldGetAndSetText() {
        choiceRequest.setText("test");

        assertThat(choiceRequest.getText()).isEqualTo("test");
    }
}
