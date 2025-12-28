package com.herny.fitness.controller;

import com.herny.fitness.dto.ActivityRequset;
import com.herny.fitness.dto.ActivityResponse;
import com.herny.fitness.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activites")
@RequiredArgsConstructor

public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequset activityRequset){
        return  ResponseEntity.ok(activityService.trackActivity(activityRequset));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> trackActivity(@RequestHeader (value = "x-value-id") String userId)
    {
        return ResponseEntity.ok(activityService.getUserActivtity(userId));
     }

}

