package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ChoiceVoteCountTest {

    @Test
    public void shouldCreateNewChoiceVoteCount() {
        Long choiceId = 1L;
        Long voteCount = 100L;

        ChoiceVoteCount choiceVoteCount = new ChoiceVoteCount(choiceId, voteCount);

        assertThat(choiceVoteCount).isNotNull();
        assertThat(choiceVoteCount.getChoiceId()).isEqualTo(choiceId);
        assertThat(choiceVoteCount.getVoteCount()).isEqualTo(voteCount);
    }

    @Test
    public void shouldGetAndSetChoiceId() {
        ChoiceVoteCount choiceVoteCount = new ChoiceVoteCount(0L, 0L);

        choiceVoteCount.setChoiceId(1L);

        assertThat(choiceVoteCount.getChoiceId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetAndSetVoteCount() {
        ChoiceVoteCount choiceVoteCount = new ChoiceVoteCount(0L ,0L);

        choiceVoteCount.setVoteCount(100L);

        assertThat(choiceVoteCount.getVoteCount()).isEqualTo(100L);
    }

    @Test
    public void shouldNotEqualAnotherChoiceVoteCountWithADifferentChoiceId() {
        ChoiceVoteCount choiceVoteCount1 = new ChoiceVoteCount(1L, 100L);
        ChoiceVoteCount choiceVoteCount2 = new ChoiceVoteCount(2L, 100L);

        assertThat(choiceVoteCount1).isNotEqualTo(choiceVoteCount2);
    }

    @Test
    public void shouldNotEqualAnotherChoiceVoteCountWithADifferentVoteCount() {
        ChoiceVoteCount choiceVoteCount1 = new ChoiceVoteCount(1L, 100L);
        ChoiceVoteCount choiceVoteCount2 = new ChoiceVoteCount(1L, 200L);

        assertThat(choiceVoteCount1).isNotEqualTo(choiceVoteCount2);
    }
}