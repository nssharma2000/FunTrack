package com.example.backend.repositories;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.backend.entities.TrackingSession;

public interface TrackingSessionRepository
        extends JpaRepository<TrackingSession, Long> {

    /*
     * Find the currently active session for the user.
     */
    Optional<TrackingSession> findByUserIdAndStoppedAtIsNull(Long userId);

    /*
     * Used for calculating historical gameplay/streaks.
     */
    List<TrackingSession> findByUserIdAndStoppedAtIsNotNullOrderByStartedAtAsc(
        Long userId
    );

    /*
     * Prevents accidentally allowing two active sessions.
     */
    boolean existsByUserIdAndStoppedAtIsNull(Long userId);

}