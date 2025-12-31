package com.herny.fitness.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.herny.fitness.model.Activity;
import com.herny.fitness.model.Recommendation;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class UserResponse {

    private String id;
    private String email;
    private String firstName;
    private String lastName;
    private String password;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private List<Activity> activityList=new ArrayList<>();

    private List<Recommendation> recommendationList=new ArrayList<>();
}
