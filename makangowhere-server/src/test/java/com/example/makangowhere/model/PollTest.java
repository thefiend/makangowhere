package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

import com.example.makangowhere.repository.PollRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class PollTest {

    @Mock
    private PollRepository pollRepository;

    @InjectMocks
    private Poll poll;

    @Test
    public void shouldGetAndSetId() {
        poll.setId(1L);

        assertThat(poll.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldSetChoices() {
        poll = new Poll();
        List<Choice> choices = new ArrayList<Choice>();
        choices.add(new Choice());
        choices.add(new Choice());
        poll.setChoices(choices);

        assertThat(poll.getChoices()).isEqualTo(choices);
    }

    @Test
    public void shouldCreateNewPoll() {
        String question = "What is your favorite color?";
        Instant expirationDateTime = Instant.now().plusSeconds(3600);

        poll = new Poll();
        poll.setQuestion(question);
        poll.setExpirationDateTime(expirationDateTime);

        assertThat(poll).isNotNull();
        assertThat(poll.getQuestion()).isEqualTo(question);
        assertThat(poll.getExpirationDateTime()).isEqualTo(expirationDateTime);
    }

    @Test
    public void shouldAddChoiceToPoll() {
        Choice choice = new Choice("Red");

        poll.addChoice(choice);

        assertThat(poll.getChoices()).contains(choice);
        assertThat(choice.getPoll()).isEqualTo(poll);
    }

    @Test
    public void shouldRemoveChoiceFromPoll() {
        Choice choice = new Choice("Red");

        poll.addChoice(choice);
        poll.removeChoice(choice);

        assertThat(poll.getChoices()).doesNotContain(choice);
        assertThat(choice.getPoll()).isNull();
    }

    @Test
    public void shouldSavePollToRepository() {
        pollRepository.save(poll);

        verify(pollRepository).save(poll);
    }
}