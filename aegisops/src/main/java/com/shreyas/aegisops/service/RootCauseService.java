package com.shreyas.aegisops.service;

import com.shreyas.aegisops.entity.ApiMetric;
import org.springframework.stereotype.Service;

@Service
public class RootCauseService {

    public String suggestRootCause(ApiMetric metric) {

        // Server error
        if (metric.getStatusCode() >= 500) {

            return "Possible server-side application failure";
        }

        // Unauthorized
        if (metric.getStatusCode() == 401) {

            return "Possible authentication or JWT issue";
        }

        // Forbidden
        if (metric.getStatusCode() == 403) {

            return "Possible authorization or role permission issue";
        }

        // Not found
        if (metric.getStatusCode() == 404) {

            return "Possible invalid endpoint or resource not found";
        }

        // Slow API
        if (metric.getResponseTime() > 2000) {

            return "Possible database, external API, network, or processing latency";
        }

        return "No obvious root cause detected";
    }
}