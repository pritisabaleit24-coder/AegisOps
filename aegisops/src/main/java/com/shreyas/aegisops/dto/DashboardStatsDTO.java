package com.shreyas.aegisops.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDTO {

    private long totalRequests;

    private long totalFailures;

    private long serverErrors;

    private long clientErrors;

    private double averageResponseTime;

    private long openIncidents;

    private long highSeverityIncidents;

    private double failureRate;

    private long lowSeverityIncidents;
    private long mediumSeverityIncidents;
    private long criticalSeverityIncidents;
}