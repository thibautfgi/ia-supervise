package com.timetravel.aimoteur.controller;

import com.timetravel.aimoteur.dto.RecommendationDtos.QuizRequest;
import com.timetravel.aimoteur.dto.RecommendationDtos.RecommendationResponse;
import com.timetravel.aimoteur.service.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint du quiz de recommandation personnalisee. */
@RestController
@RequestMapping("/api/recommendation")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping
    public RecommendationResponse recommend(@Valid @RequestBody QuizRequest request) {
        return recommendationService.recommend(request.answers());
    }
}
