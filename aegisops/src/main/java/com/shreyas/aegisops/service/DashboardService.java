package com.shreyas.aegisops.service;

import com.shreyas.aegisops.dto.DashboardStatsDTO;
import com.shreyas.aegisops.dto.EndpointFailureDTO;
import com.shreyas.aegisops.dto.SlowEndpointDTO;
import com.shreyas.aegisops.entity.ApiMetric;
import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import com.shreyas.aegisops.enums.TimeRange;
import com.shreyas.aegisops.repository.ApiMetricRepository;
import com.shreyas.aegisops.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private ApiMetricRepository apiMetricRepository;

    @Autowired
    private IncidentRepository incidentRepository;


//    public DashboardStatsDTO getDashboardStats() {
//
//        // Get all API metrics
//        long totalRequests =
//                apiMetricRepository.count();
//
//        // Server errors (500+)
//        long serverErrors =
//                apiMetricRepository
//                        .countByStatusCodeGreaterThanEqual(500);
//
//        // Client errors (400-499)
//        long clientErrors =
//                apiMetricRepository
//                        .countByStatusCodeBetween(400, 499);
//
//        // Total failures
//        long totalFailures =
//                serverErrors + clientErrors;
//        double failureRate = 0;
//
//        if (totalRequests > 0) {
//            failureRate =
//                    ((double) totalFailures / totalRequests) * 100;
//        }
//
//        // Calculate average response time
//        Double averageResponseTime =
//                apiMetricRepository.findAverageResponseTime();
//
//        if (averageResponseTime == null) {
//            averageResponseTime = 0.0;
//        }
//
//
//        // Open incidents
//        long openIncidents =
//                incidentRepository.countByStatus(
//                        IncidentStatus.OPEN
//                );
//
//
//        // High severity incidents
//        long highSeverityIncidents =
//                incidentRepository.countBySeverity(
//                        IncidentSeverity.HIGH
//                );
//
//
//
//
//        return new DashboardStatsDTO(
//                totalRequests,
//                totalFailures,
//                serverErrors,
//                clientErrors,
//                averageResponseTime,
//                openIncidents,
//                highSeverityIncidents,
//                failureRate,
//                lowSeverityIncidents,
//                mediumSeverityIncidents,
//                criticalSeverityIncidents
//        );
//    }
    public List<EndpointFailureDTO> getMostFailingEndpoints() {

        return apiMetricRepository.findMostFailingEndpoints();
    }

    public List<SlowEndpointDTO> getSlowestEndpoints() {

        return apiMetricRepository.findSlowestEndpoints();
    }

    public DashboardStatsDTO getStatsByTimeRange(TimeRange range) {

        LocalDateTime startTime;

        switch (range) {

            case ONE_HOUR:
                startTime = LocalDateTime.now().minusHours(1);
                break;

            case TWENTY_FOUR_HOURS:
                startTime = LocalDateTime.now().minusHours(24);
                break;

            case SEVEN_DAYS:
                startTime = LocalDateTime.now().minusDays(7);
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid time range"
                );
        }

        List<ApiMetric> metrics =
                apiMetricRepository.findMetricsSince(startTime);

        long totalRequests = metrics.size();

        long totalFailures = metrics.stream()
                .filter(m -> m.getStatusCode() >= 400)
                .count();

        long serverErrors = metrics.stream()
                .filter(m -> m.getStatusCode() >= 500)
                .count();

        long clientErrors = metrics.stream()
                .filter(m ->
                        m.getStatusCode() >= 400 &&
                                m.getStatusCode() < 500
                )
                .count();

        double averageResponseTime = metrics.stream()
                .mapToLong(ApiMetric::getResponseTime)
                .average()
                .orElse(0);

        double failureRate = 0;

        if (totalRequests > 0) {
            failureRate =
                    ((double) totalFailures / totalRequests) * 100;
        }

        long openIncidents =
                incidentRepository.countByStatus(
                        IncidentStatus.OPEN
                );

        long lowSeverityIncidents =
                incidentRepository.countBySeverity(
                        IncidentSeverity.LOW
                );

        long mediumSeverityIncidents =
                incidentRepository.countBySeverity(
                        IncidentSeverity.MEDIUM
                );

        long highSeverityIncidents =
                incidentRepository.countBySeverity(
                        IncidentSeverity.HIGH
                );

        long criticalSeverityIncidents =
                incidentRepository.countBySeverity(
                        IncidentSeverity.CRITICAL
                );
        return new DashboardStatsDTO(
                totalRequests,
                totalFailures,
                serverErrors,
                clientErrors,
                averageResponseTime,
                openIncidents,
                highSeverityIncidents,
                failureRate,
                lowSeverityIncidents,
                mediumSeverityIncidents,
                criticalSeverityIncidents
        );


    }


}