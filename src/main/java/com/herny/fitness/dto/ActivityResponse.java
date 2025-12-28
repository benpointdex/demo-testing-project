package com.herny.fitness.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.herny.fitness.model.ActivityType;
import com.herny.fitness.model.Recommendation;
import com.herny.fitness.model.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActivityResponse {
    private String id;
    private String userId;

    private ActivityType activityType;

    private Map<String, Object> additionalMetrics;


    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


}
