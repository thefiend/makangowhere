package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

public class PollRequestTest {
    @InjectMocks
    private PollRequest pollRequest;

    @BeforeEach
    public void setup() {
        pollRequest = new PollRequest();
    }

    @Test
    public void shouldGetAndSetQuestion() {
        pollRequest.setQuestion("Test Question");

        assertThat(pollRequest.getQuestion()).isEqualTo("Test Question");
    }

    @Test
    public void shouldGetAndSetChoices() {
        List<ChoiceRequest> choiceRequests = List.of(new ChoiceRequest(), new ChoiceRequest());
        pollRequest.setChoices(choiceRequests);

        assertThat(pollRequest.getChoices()).isEqualTo(choiceRequests);
    }

    @Test
    public void shouldGetAndSetPollLength() {
        PollLength pollLength = new PollLength();
        pollLength.setDays(1);
        pollLength.setHours(2);

        pollRequest.setPollLength(pollLength);

        assertThat(pollRequest.getPollLength()).isEqualTo(pollLength);
    }
}
