package com.example.demo.controller;

import com.example.demo.entity.Profile;
import com.example.demo.repository.ProfileRepository;
import com.example.demo.service.ProfileSimilarityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/profiles")
@CrossOrigin
public class ProfileController {
    private final ProfileRepository repository;
    private final ProfileSimilarityService similarityService;

    public ProfileController(ProfileRepository repository,
            ProfileSimilarityService similarityService) {
        this.repository = repository;
        this.similarityService = similarityService;
    }

    // ✅ 全プロフィール取得（GET）
    @GetMapping
    public List<Profile> getAllProfiles() {
        return repository.findAll();
    }

    // 類似プロフィール取得（POST）
    @PostMapping("/similar")
    public List<Profile> getSimilarProfiles(@RequestBody Profile base) {
        List<Profile> all = repository.findAll();
        return similarityService.findSimilar(base, all, 5);
    }
}