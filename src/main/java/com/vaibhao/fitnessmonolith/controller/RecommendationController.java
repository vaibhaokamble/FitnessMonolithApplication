package com.vaibhao.fitnessmonolith.controller;

import com.vaibhao.fitnessmonolith.DTO.Request.RecommendationRequestDTO;
import com.vaibhao.fitnessmonolith.DTO.Response.ApiResponse;
import com.vaibhao.fitnessmonolith.model.RecommendationModel;
import com.vaibhao.fitnessmonolith.service.RecommendationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<ApiResponse<RecommendationModel>> generateRecommendation(@Valid @RequestBody RecommendationRequestDTO recommendationRequestDTO) {
        RecommendationModel response = recommendationService.generateRecommendation(recommendationRequestDTO);
        return ResponseEntity.ok(ApiResponse.success(response, "Recommendation generated successfully"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<RecommendationModel>>> getUserRecommendation(@Valid @PathVariable String userId) {
        List<RecommendationModel> response = recommendationService.getUserRecommendation(userId);
        return ResponseEntity.ok(ApiResponse.success(response, "User recommendations retrieved successfully"));
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<ApiResponse<List<RecommendationModel>>> getActivityRecommendation(@Valid @PathVariable String activityId) {
        List<RecommendationModel> response = recommendationService.getActivityRecommendation(activityId);
        return ResponseEntity.ok(ApiResponse.success(response, "Activity recommendations retrieved successfully"));
    }
}