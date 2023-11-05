package com.example.makangowhere.repository;

import com.example.makangowhere.model.Poll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PollRepositoryTest {

    @Mock
    private PollRepository pollRepository;

    @Test
    @DisplayName("Test findById() method")
    public void testFindById() {
        Long pollId = 1L;

        when(pollRepository.findById(pollId)).thenReturn(Optional.of(new Poll()));
        Optional<Poll> poll = pollRepository.findById(pollId);

        verify(pollRepository, times(1)).findById(pollId);
        assertThat(poll).isPresent();
    }

    @Test
    @DisplayName("Test findByCreatedBy() method")
    public void testFindByCreatedBy() {
        Long userId = 1L;
        Pageable pageable = mock(Pageable.class);
        Page<Poll> polls = new PageImpl<>(Collections.singletonList(new Poll()));

        when(pollRepository.findByCreatedBy(userId, pageable)).thenReturn(polls);
        Page<Poll> pollsResult = pollRepository.findByCreatedBy(userId, pageable);

        verify(pollRepository, times(1)).findByCreatedBy(userId, pageable);
        assertThat(pollsResult).isNotEmpty();
    }

    @Test
    @DisplayName("Test countByCreatedBy() method")
    public void testCountByCreatedBy() {
        Long userId = 1L;

        when(pollRepository.countByCreatedBy(userId)).thenReturn(1L);
        long count = pollRepository.countByCreatedBy(userId);

        verify(pollRepository, times(1)).countByCreatedBy(userId);
        assertEquals(1, count);
    }

    @Test
    @DisplayName("Test findByIdIn() method")
    public void testFindByIdIn() {
        List<Long> pollIds = Arrays.asList(1L, 2L, 3L);

        List<Poll> polls = Collections.singletonList(new Poll());
        when(pollRepository.findByIdIn(pollIds)).thenReturn(polls);
        List<Poll> pollsResult = pollRepository.findByIdIn(pollIds);

        verify(pollRepository, times(1)).findByIdIn(pollIds);
        assertThat(pollsResult).isNotEmpty();
    }

    @Test
    @DisplayName("Test findByIdIn() method with sort")
    public void testFindByIdInWithSort() {
        List<Long> pollIds = Arrays.asList(1L, 2L, 3L);
        Sort sort = Sort.by(Sort.Direction.ASC, "createdAt");

        List<Poll> polls = Collections.singletonList(new Poll());
        when(pollRepository.findByIdIn(pollIds, sort)).thenReturn(polls);
        List<Poll> pollsResult = pollRepository.findByIdIn(pollIds, sort);

        verify(pollRepository, times(1)).findByIdIn(pollIds, sort);
        assertThat(pollsResult).isNotEmpty();
    }
}