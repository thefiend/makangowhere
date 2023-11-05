package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

public class VoteRequestTest {
    @InjectMocks
    private VoteRequest voteRequest;

    @BeforeEach
    public void setup() {
        voteRequest = new VoteRequest();
    }

    @Test
    public void shouldGetAndSetText() {
        voteRequest.setChoiceId(1L);

        assertThat(voteRequest.getChoiceId()).isEqualTo(1L);
    }
}
