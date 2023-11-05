package com.example.makangowhere.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import

org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.GrantedAuthority;

import com.example.makangowhere.model.Choice;
import com.example.makangowhere.model.Poll;
import com.example.makangowhere.model.User;
import com.example.makangowhere.payload.PagedResponse;
import com.example.makangowhere.payload.PollResponse;
import com.example.makangowhere.repository.PollRepository;
import com.example.makangowhere.repository.UserRepository;
import com.example.makangowhere.repository.VoteRepository;
import com.example.makangowhere.security.UserPrincipal;
import com.example.makangowhere.util.ModelMapper;

@ExtendWith(MockitoExtension.class)
public class PollServiceTest {

    @Mock
    private PollRepository pollRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private VoteRepository voteRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private PollService pollService;

    private UserPrincipal currentUser;

    private User mockUser;


    @BeforeEach
    public void setup() {
        currentUser = new UserPrincipal(1L, "name", "username",
                "email@email.com", "p@ssw0rd", new ArrayList<GrantedAuthority>());

        mockUser = new User("name", "username", "email@email.com", "p@ssw0rd");
        mockUser.setId(1L);
    }

    @Test
    public void getAllPolls_shouldReturnEmptyPagedResponse_whenThereAreNoPolls() {
        when(pollRepository.findAll(any(Pageable.class))).thenReturn(Page.empty());

        PagedResponse<PollResponse> pagedResponse = pollService.getAllPolls(currentUser, 0, 10);

        assertEquals(Collections.emptyList(), pagedResponse.getContent());
        assertEquals(0, pagedResponse.getPage());
        assertEquals(0, pagedResponse.getSize());
        assertEquals(0, pagedResponse.getTotalElements());
        assertEquals(1, pagedResponse.getTotalPages());
        assertTrue(pagedResponse.isLast());
    }

    @Test
    public void getAllPolls_shouldReturnPagedResponseWithPollResponses_whenThereArePolls() {
        Poll poll = new Poll();
        poll.setId(1L);
        poll.setQuestion("What's your favorite food?");
        Instant now = Instant.now();
        Instant expirationDateTime = now.plus(Duration.ofDays(2));
        poll.setExpirationDateTime(expirationDateTime);
        List<Choice> choices = new ArrayList<Choice>();

        Choice choice1 = new Choice();
        choice1.setId(1L);
        choice1.setText("Choice 1");
        choices.add(choice1);

        Choice choice2 = new Choice();
        choice2.setId(1L);
        choice2.setText("Choice 1");
        choices.add(choice2);

        poll.setChoices(choices);
        poll.setCreatedBy(currentUser.getId());

        Page<Poll> polls = new PageImpl<>(Collections.singletonList(poll));
        when(pollRepository.findAll(any(Pageable.class))).thenReturn(polls);
        when(userRepository.findByIdIn(Mockito.<Long>anyList())).thenReturn(List.of(mockUser));

        PagedResponse<PollResponse> allPolls = pollService.getAllPolls(null, 1, 10);

        assertEquals(0, allPolls.getPage());
        assertEquals(1, allPolls.getSize());
        assertEquals(1, allPolls.getTotalElements());
        assertEquals(1, allPolls.getTotalPages());
        assertEquals(true, allPolls.isLast());
    }
}