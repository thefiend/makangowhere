package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

public class ChoiceResponseTest {
    @InjectMocks
    private ChoiceResponse choiceResponse;

    @BeforeEach
    public void setup() {
        choiceResponse = new ChoiceResponse();
    }

    @Test
    public void shouldGetAndSetId() {
        choiceResponse.setId(1L);

        assertThat(choiceResponse.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetText() {
        choiceResponse.setText("test");

        assertThat(choiceResponse.getText()).isEqualTo("test");
    }

    @Test
    public void shouldGetAndSetVoteCount() {
        choiceResponse.setVoteCount(20L);

        assertThat(choiceResponse.getVoteCount()).isEqualTo(20L);
    }
}
