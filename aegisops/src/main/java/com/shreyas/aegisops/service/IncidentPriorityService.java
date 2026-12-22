package com.shreyas.aegisops.service;

import com.shreyas.aegisops.enums.IncidentSeverity;
import org.springframework.stereotype.Service;

@Service
public class IncidentPriorityService {

    public IncidentSeverity calculateSeverity(
            int statusCode,
            long responseTime,
            int occurrenceCount
    ) {

        // Critical: server failure occurring repeatedly
        if (statusCode >= 500 && occurrenceCount >= 5) {
            return IncidentSeverity.CRITICAL;
        }

        // High: server error
        if (statusCode >= 500) {
            return IncidentSeverity.HIGH;
        }

        // High: extremely slow API
        if (responseTime > 5000) {
            return IncidentSeverity.HIGH;
        }

        // Medium: slow API
        if (responseTime > 2000) {
            return IncidentSeverity.MEDIUM;
        }

        return IncidentSeverity.LOW;
    }
}