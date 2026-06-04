package com.vaibhao.fitnessmonolith.controller;

import com.vaibhao.fitnessmonolith.DTO.Request.ActivityRequestDTO;
import com.vaibhao.fitnessmonolith.DTO.Response.ActivityResponseDTO;
import com.vaibhao.fitnessmonolith.DTO.Response.ApiResponse;
import com.vaibhao.fitnessmonolith.service.ActivityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ApiResponse<ActivityResponseDTO>> tractActivity(@Valid @RequestBody ActivityRequestDTO activityRequestDTO) {
        ActivityResponseDTO response = activityService.tractActivity(activityRequestDTO);
        return ResponseEntity.ok(ApiResponse.success(response, "Activity tracked successfully"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<ActivityResponseDTO>>> getUserActivities(@PathVariable String userId) {
        List<ActivityResponseDTO> response = activityService.getUserActivities(userId);
        return ResponseEntity.ok(ApiResponse.success(response, "User activities retrieved successfully"));
    }
}
