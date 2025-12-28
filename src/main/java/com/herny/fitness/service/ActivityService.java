package com.herny.fitness.service;

import com.herny.fitness.dto.ActivityRequset;
import com.herny.fitness.dto.ActivityResponse;
import com.herny.fitness.model.Activity;
import com.herny.fitness.model.User;
import com.herny.fitness.repository.ActivityRepository;
import com.herny.fitness.repository.UserRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public  ActivityResponse trackActivity(ActivityRequset activityRequset) {

        User user=userRepository.findById(activityRequset.getUserId()).orElseThrow(() -> new RuntimeException("Invalid user: " + activityRequset.getUserId()));
        Activity activity=Activity.builder()
                .user(user)
                        .activityType(activityRequset.getActivityType())
                                .duration(activityRequset.getDuration())
                                        .caloriesBurned(activityRequset.getCaloriesBurned())
                                                .startTime(activityRequset.getStartTime())
                                                        .additionalMetrics(activityRequset.getAdditionalMetrics())
                                                                .build();
        Activity savedActivity = activityRepository.save(activity);
        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity activity) {
        ActivityResponse response= new ActivityResponse();
        response.setId(activity.getId());
        response.setUserId(activity.getUser().getId());
        response.setActivityType(activity.getActivityType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());
        return response;
    }

    public  List<ActivityResponse> getUserActivtity(String userId) {

        List<Activity> activityList = activityRepository.findByUserId(userId);
        return activityList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}
