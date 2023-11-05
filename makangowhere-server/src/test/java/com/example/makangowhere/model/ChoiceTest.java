package com.example.makangowhere.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ChoiceTest {

    @Test
    public void shouldGetSetId() {
        Choice choice = new Choice("Red");

        choice.setId(1L);

        assertThat(choice.getId()).isEqualTo(1L);
    }

    @Test
    public void shouldGetSetText() {
        Choice choice = new Choice("Red");

        choice.setText("Blue");

        assertThat(choice.getText()).isEqualTo("Blue");
    }

    @Test
    public void shouldCreateNewChoice() {
        String text = "Red";

        Choice choice = new Choice(text);

        assertThat(choice).isNotNull();
        assertThat(choice.getText()).isEqualTo(text);
    }

    @Test
    public void shouldSetAndGetPoll() {
        Choice choice = new Choice();
        Poll poll = new Poll();

        choice.setPoll(poll);

        assertThat(choice.getPoll()).isEqualTo(poll);
    }

    @Test
    public void shouldEqualAnotherChoiceWithTheSameId() {
        Choice choice1 = new Choice();
        choice1.setId(1L);
        Choice choice2 = new Choice();
        choice2.setId(1L);

        assertThat(choice1).isEqualTo(choice2);
    }

    @Test
    public void shouldNotEqualAnotherChoiceWithADifferentId() {
        Choice choice1 = new Choice();
        choice1.setId(1L);
        Choice choice2 = new Choice();
        choice2.setId(2L);

        assertThat(choice1).isNotEqualTo(choice2);
    }

    @Test
    public void shouldHaveTheSameHashCodeAsAnotherChoiceWithTheSameId() {
        Choice choice1 = new Choice();
        choice1.setId(1L);
        Choice choice2 = new Choice();
        choice2.setId(1L);

        assertThat(choice1.hashCode()).isEqualTo(choice2.hashCode());
    }

    @Test
    public void shouldHaveADifferentHashCodeAsAnotherChoiceWithADifferentId() {
        Choice choice1 = new Choice();
        choice1.setId(1L);
        Choice choice2 = new Choice();
        choice2.setId(2L);

        assertThat(choice1.hashCode()).isNotEqualTo(choice2.hashCode());
    }
}