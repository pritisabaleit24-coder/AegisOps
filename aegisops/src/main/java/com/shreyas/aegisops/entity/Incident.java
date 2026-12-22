package com.shreyas.aegisops.entity;

import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Incident {

    @Id
    private String id;

    private String title;

    private String description;

    private String endpoint;

    private String method;

    private int statusCode;

    private long responseTime;

    private IncidentSeverity severity;

    private IncidentStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private int occurrenceCount;
    private String rootCause;
}