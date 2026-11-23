package com.example.backend.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.DailyTrackingResponse;
import com.example.backend.dto.StartTrackingRequest;
import com.example.backend.dto.TrackingHistoryResponse;
import com.example.backend.dto.TrackingResponse;
import com.example.backend.dto.TrackingStopResponse;
import com.example.backend.dto.UpdateTrackingProgressRequest;
import com.example.backend.entities.User;
import com.example.backend.repositories.UserRepository;
import com.example.backend.services.TrackingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/tracking")
@Validated

public class TrackingController {


    private final TrackingService trackingService;
    private final UserRepository userRepository;

    /* ---------------------------------------------------------------------- */
    /*                                START                                   */
    /* ---------------------------------------------------------------------- */

    @PostMapping("/start")
    public ResponseEntity<TrackingResponse> startTracking(
        @AuthenticationPrincipal(expression = "username") String email,
        @Valid @RequestBody StartTrackingRequest request
    ) 
    {
        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        TrackingResponse response =
            trackingService.startTracking(userId, request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }


    /* ---------------------------------------------------------------------- */
    /*                                ACTIVE                                  */
    /* ---------------------------------------------------------------------- */

    @GetMapping("/active")
    public ResponseEntity<TrackingResponse> getActiveTracking(@AuthenticationPrincipal(expression = "username") String email) 
    {
        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();


        TrackingResponse response =
            trackingService.getActiveTracking(userId);

        return ResponseEntity.ok(response);
    }


    /* ---------------------------------------------------------------------- */
    /*                                 STOP                                    */
    /* ---------------------------------------------------------------------- */

    @PostMapping("/stop")
    public ResponseEntity<TrackingStopResponse> stopTracking(
        @AuthenticationPrincipal(expression = "username") String email
    ) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        TrackingStopResponse response =
            trackingService.stopTracking(userId);

        return ResponseEntity.ok(response);
    }


    /* ---------------------------------------------------------------------- */
    /*                               PROGRESS                                  */
    /* ---------------------------------------------------------------------- */

    @PatchMapping("/progress")
    public ResponseEntity<TrackingResponse> updateProgress(
        @AuthenticationPrincipal(expression = "username") String email,
        @Valid @RequestBody UpdateTrackingProgressRequest request
    ) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        TrackingResponse response =
            trackingService.updateProgress(
                userId,
                request
            );

        return ResponseEntity.ok(response);
    }


    /* ---------------------------------------------------------------------- */
    /*                                STREAK                                   */
    /* ---------------------------------------------------------------------- */

    @GetMapping("/streak")
    public ResponseEntity<Integer> getCurrentStreak(
        @AuthenticationPrincipal(expression = "username") String email
    ) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        int streak =
            trackingService.getCurrentStreak(
                userId
            );

        return ResponseEntity.ok(streak);
    }


    /* ---------------------------------------------------------------------- */
    /*                           DAILY STATISTICS                              */
    /* ---------------------------------------------------------------------- */

    @GetMapping("/daily")
    public ResponseEntity<List<DailyTrackingResponse>> getDailyTracking(
        @AuthenticationPrincipal(expression = "username") String email,
        @RequestParam LocalDate startDate,
        @RequestParam LocalDate endDate
    ) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        List<DailyTrackingResponse> response =
            trackingService.getDailyTracking(
                userId,
                startDate,
                endDate
            );

        return ResponseEntity.ok(response);
    }


    /* ---------------------------------------------------------------------- */
    /*                                HISTORY                                  */
    /* ---------------------------------------------------------------------- */

    @GetMapping("/history")
    public ResponseEntity<List<TrackingHistoryResponse>> getHistory(
        @AuthenticationPrincipal(expression = "username") String email
    ) {

        User user = userRepository.findByEmail(email).orElseThrow();
        Long userId = user.getId();

        List<TrackingHistoryResponse> response =
            trackingService.getHistory(
                userId
            );

        return ResponseEntity.ok(response);
    }
}