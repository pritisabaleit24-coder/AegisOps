package com.shreyas.aegisops.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncidentSummaryDTO {

    private long totalIncidents;

    private long openIncidents;

    private long inProgressIncidents;

    private long resolvedIncidents;

    private long lowSeverityIncidents;

    private long mediumSeverityIncidents;

    private long highSeverityIncidents;

    private long criticalSeverityIncidents;
}