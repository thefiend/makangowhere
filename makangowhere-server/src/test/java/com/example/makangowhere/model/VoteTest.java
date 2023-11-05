package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)

public
class VoteTest {

    @InjectMocks
    private Vote vote;

    @BeforeEach
    public void setUp() {
        vote = new Vote();
    }

    @Test
    public void shouldGetAndSetId() {
        vote.setId(1L);

        assertThat(vote.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetPoll() {
        Poll poll = new Poll();
        vote.setPoll(poll);

        assertThat(vote.getPoll()).isEqualTo(poll);
    }

    @Test
    public void shouldGetAndSetChoice() {
        Choice choice = new Choice();
        vote.setChoice(choice);

        assertThat(vote.getChoice()).isEqualTo(choice);
    }

    @Test
    public void shouldGetAndSetUser() {
        User user = new User();
        vote.setUser(user);

        assertThat(vote.getUser()).isEqualTo(user);
    }
}