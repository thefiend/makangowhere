package com.example.makangowhere.payload;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import static org.assertj.core.api.Assertions.assertThat;

public class PollLengthTest {
    @InjectMocks
    private PollLength pollLength;

    @BeforeEach
    public void setup() {
        pollLength = new PollLength();
    }

    @Test
    public void shouldGetAndSetDays() {
        pollLength.setDays(1);

        assertThat(pollLength.getDays()).isEqualTo(1);
    }

    @Test
    public void shouldGetAndSetHours() {
        pollLength.setHours(99);

        assertThat(pollLength.getHours()).isEqualTo(99);
    }
}
