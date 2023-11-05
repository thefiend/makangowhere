package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import java.util.List;

public class PollResponseTest {
    @InjectMocks
    private PollResponse pollResponse;

    @BeforeEach
    public void setup() {
        pollResponse = new PollResponse();
    }

    @Test
    public void shouldGetAndSetId() {
        pollResponse.setId(1L);

        assertThat(pollResponse.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetQuestion() {
        pollResponse.setQuestion("Test Question");

        assertThat(pollResponse.getQuestion()).isEqualTo("Test Question");
    }

    @Test
    public void shouldGetAndSetChoices() {
        List<ChoiceResponse> choiceResponses = List.of(new ChoiceResponse(), new ChoiceResponse());
        pollResponse.setChoices(choiceResponses);

        assertThat(pollResponse.getChoices()).isEqualTo(choiceResponses);
    }

    @Test
    public void shouldGetAndSetCreatedBy() {
        UserSummary user = new UserSummary(1L, "testuser", "Test User");
        pollResponse.setCreatedBy(user);

        assertThat(pollResponse.getCreatedBy()).isEqualTo(user);
    }

    @Test
    public void shouldGetAndSetCreationDateTime() {
        Instant now = Instant.now();
        pollResponse.setCreationDateTime(now);

        assertThat(pollResponse.getCreationDateTime()).isEqualTo(now);
    }

    @Test
    public void shouldGetAndSetExpirationDateTime() {
        Instant now = Instant.now();
        pollResponse.setExpirationDateTime(now);

        assertThat(pollResponse.getExpirationDateTime()).isEqualTo(now);
    }

    @Test
    public void shouldGetAndSetExpired() {
        pollResponse.setExpired(true);

        assertThat(pollResponse.getExpired()).isEqualTo(true);
    }

    @Test
    public void shouldGetAndSetShareLink() {
        pollResponse.setShareLink("www.test.com");

        assertThat(pollResponse.getShareLink()).isEqualTo("www.test.com");
    }

    @Test
    public void shouldGetAndSetSelectedChoice() {
        pollResponse.setSelectedChoice(2L);

        assertThat(pollResponse.getSelectedChoice()).isEqualTo(2L);
    }

    @Test
    public void shouldGetAndSetTotalVotes() {
        pollResponse.setTotalVotes(2L);

        assertThat(pollResponse.getTotalVotes()).isEqualTo(2L);
    }
}
