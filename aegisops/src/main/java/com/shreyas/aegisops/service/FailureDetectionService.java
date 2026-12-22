package com.shreyas.aegisops.service;

import com.shreyas.aegisops.entity.ApiMetric;
import com.shreyas.aegisops.entity.Incident;
import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class FailureDetectionService {

    private static final long SLOW_API_THRESHOLD = 2000;

    @Autowired
    private IncidentService incidentService;
    @Autowired
    private RootCauseService rootCauseService;
    @Autowired
    private IncidentPriorityService incidentPriorityService;
    public void analyzeMetric(ApiMetric metric) {

        // 1. Server error
        if (metric.getStatusCode() >= 500) {

            handleIncident(
                    metric,
                    "API Server Error",
                    "API returned HTTP status "
                            + metric.getStatusCode(),
                    IncidentSeverity.HIGH
            );

            return;
        }

        // 2. Slow API
        if (metric.getResponseTime() > SLOW_API_THRESHOLD) {

            handleIncident(
                    metric,
                    "Slow API Response",
                    "API response time exceeded "
                            + SLOW_API_THRESHOLD + " ms",
                    IncidentSeverity.MEDIUM
            );
        }
    }

    private void handleIncident(
            ApiMetric metric,
            String title,
            String description,
            IncidentSeverity severity
    ) {

        Optional<Incident> existingIncident =
                incidentService.findOpenIncident(
                        metric.getEndpoint()
                );

        // Existing incident found
        if (existingIncident.isPresent()) {

            Incident incident = existingIncident.get();


            incident.setOccurrenceCount(
                    incident.getOccurrenceCount() + 1
            );
            IncidentSeverity calculatedSeverity =
                    incidentPriorityService.calculateSeverity(
                            metric.getStatusCode(),
                            metric.getResponseTime(),
                            incident.getOccurrenceCount()
                    );

            incident.setSeverity(calculatedSeverity);

            incident.setUpdatedAt(LocalDateTime.now());

            incidentService.createIncident(incident);

            return;
        }

        // No existing incident → create new one
        Incident incident = new Incident();

        incident.setTitle(title);
        incident.setDescription(description);
        incident.setEndpoint(metric.getEndpoint());
        incident.setMethod(metric.getMethod());
        incident.setStatusCode(metric.getStatusCode());
        incident.setResponseTime(metric.getResponseTime());

        IncidentSeverity calculatedSeverity =
                incidentPriorityService.calculateSeverity(
                        metric.getStatusCode(),
                        metric.getResponseTime(),
                        1
                );

        incident.setSeverity(calculatedSeverity);
        incident.setStatus(IncidentStatus.OPEN);

        incident.setOccurrenceCount(1);
        String rootCause =
                rootCauseService.suggestRootCause(metric);

        incident.setRootCause(rootCause);

        incident.setCreatedAt(LocalDateTime.now());
        incident.setUpdatedAt(LocalDateTime.now());

        incidentService.createIncident(incident);
    }
}