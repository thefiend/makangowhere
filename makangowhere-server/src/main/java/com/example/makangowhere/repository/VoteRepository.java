package com.example.makangowhere.repository;

import com.example.makangowhere.model.ChoiceVoteCount;
import com.example.makangowhere.model.Vote;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    @Query("SELECT NEW com.example.makangowhere.model.ChoiceVoteCount(vote.choice.id, count(vote.id)) FROM Vote vote WHERE vote.poll.id in :pollIds GROUP BY vote.choice.id")
    List<ChoiceVoteCount> countByPollIdInGroupByChoiceId(@Param("pollIds") List<Long> pollIds);

    @Query("SELECT NEW com.example.makangowhere.model.ChoiceVoteCount(vote.choice.id, count(vote.id)) FROM Vote vote WHERE vote.poll.id = :pollId GROUP BY vote.choice.id")
    List<ChoiceVoteCount> countByPollIdGroupByChoiceId(@Param("pollId") Long pollId);

    @Query("SELECT vote FROM Vote vote where vote.user.id = :userId and vote.poll.id in :pollIds")
    List<Vote> findByUserIdAndPollIdIn(@Param("userId") Long userId, @Param("pollIds") List<Long> pollIds);

    @Query("SELECT vote FROM Vote vote where vote.user.id = :userId and vote.poll.id = :pollId")
    Vote findByUserIdAndPollId(@Param("userId") Long userId, @Param("pollId") Long pollId);

    @Query("SELECT COUNT(vote.id) from Vote vote where vote.user.id = :userId")
    long countByUserId(@Param("userId") Long userId);

    @Query("SELECT vote.poll.id FROM Vote vote WHERE vote.user.id = :userId")
    Page<Long> findVotedPollIdsByUserId(@Param("userId") Long userId, Pageable pageable);
}

