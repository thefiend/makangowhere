package com.example.makangowhere.util;

import com.example.makangowhere.model.Choice;
import com.example.makangowhere.model.Poll;
import com.example.makangowhere.model.User;
import com.example.makangowhere.payload.ChoiceResponse;
import com.example.makangowhere.payload.PollResponse;
import com.example.makangowhere.payload.UserSummary;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class ModelMapperTest {

    @Test
    @DisplayName("Test mapPollToPollResponse() method")
    public void testMapPollToPollResponse() {
        Poll poll = new Poll();
        poll.setId(1L);
        poll.setQuestion("Who is the best soccer player in the world?");
        poll.setCreatedAt(Instant.now());
        poll.setExpirationDateTime(Instant.now().plusSeconds(3600));

        Choice choice1 = new Choice();
        choice1.setId(1L);
        choice1.setText("Choice 1");

        Choice choice2 = new Choice();
        choice2.setId(2L);
        choice2.setText("Choice 2");

        List<Choice> choices = List.of(choice1, choice2);
        poll.setChoices(choices);

        User creator = new User();
        creator.setId(2L);
        creator.setUsername("johndoe");
        creator.setName("John Doe");

        Map<Long, Long> choiceVotesMap = new HashMap<>();
        choiceVotesMap.put(1L, 10L);
        choiceVotesMap.put(2L, 5L);

        PollResponse pollResponse = ModelMapper.mapPollToPollResponse(poll, choiceVotesMap, creator, 1L);

        assertThat(pollResponse.getId()).isEqualTo(poll.getId());
        assertThat(pollResponse.getQuestion()).isEqualTo(poll.getQuestion());
        assertThat(pollResponse.getCreationDateTime()).isEqualTo(poll.getCreatedAt());
        assertThat(pollResponse.getExpirationDateTime()).isEqualTo(poll.getExpirationDateTime());
        assertThat(pollResponse.getExpired()).isFalse();
        assertThat(pollResponse.getShareLink()).isEqualTo("http://localhost:3000/poll/1");

        List<ChoiceResponse> choiceResponses = pollResponse.getChoices();
        assertThat(choiceResponses).hasSize(2);

        ChoiceResponse choiceResponse1 = choiceResponses.get(0);
        assertThat(choiceResponse1.getId()).isEqualTo(1L);
        assertThat(choiceResponse1.getText()).isEqualTo("Choice 1");
        assertThat(choiceResponse1.getVoteCount()).isEqualTo(10L);

        ChoiceResponse choiceResponse2 = choiceResponses.get(1);
        assertThat(choiceResponse2.getId()).isEqualTo(2L);
        assertThat(choiceResponse2.getText()).isEqualTo("Choice 2");
        assertThat(choiceResponse2.getVoteCount()).isEqualTo(5L);

        UserSummary creatorSummary = pollResponse.getCreatedBy();
        assertThat(creatorSummary.getId()).isEqualTo(creator.getId());
        assertThat(creatorSummary.getUsername()).isEqualTo(creator.getUsername());
        assertThat(creatorSummary.getName()).isEqualTo(creator.getName());

        assertThat(pollResponse.getSelectedChoice()).isEqualTo(1L);
        assertThat(pollResponse.getTotalVotes()).isEqualTo(15L);
    }
}