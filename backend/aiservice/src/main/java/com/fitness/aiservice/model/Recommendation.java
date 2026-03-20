package com.fitness.aiservice.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.Builder;
import lombok.Data;

@Document(collection = "recomendation")
@Data
@Builder
public class Recommendation {
    @Id
    private String activityId; 
    private String id; 
    private String userId; 
    private String activityType;
    private String recomendation; 
    private List<String> improvements;
    private List<String> suggestions;
    @CreatedDate
    private LocalDateTime createdAt;

}