package com.shreyas.aegisops.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "incident_timeline")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidentTimeline {

    @Id
    private String id;

    private String incidentId;

    private String action;

    private String message;

    private LocalDateTime timestamp;
}