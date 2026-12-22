package com.shreyas.aegisops.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "api_metrics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiMetric {

    @Id
    private String id;

    private String endpoint;

    private String method;

    private int statusCode;

    private long responseTime;

    private LocalDateTime timestamp;
}