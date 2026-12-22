package com.shreyas.aegisops.service;

import com.shreyas.aegisops.dto.IncidentSummaryDTO;
import com.shreyas.aegisops.entity.Incident;
import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import com.shreyas.aegisops.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private IncidentTimelineService incidentTimelineService;

    @Autowired
    private RedisService redisService;
    @Autowired
    private NotificationService notificationService;




    // =========================================================
    // CREATE INCIDENT
    // =========================================================

    public Incident createIncident(Incident incident) {

        // 1. Save incident in MongoDB
        Incident savedIncident =
                incidentRepository.save(incident);


        // 2. Add timeline
        incidentTimelineService.addTimeline(
                savedIncident.getId(),
                "INCIDENT_CREATED",
                "Incident created with status "
                        + savedIncident.getStatus()
        );


        // 3. Create notification for HIGH / CRITICAL
        if (savedIncident.getSeverity() == IncidentSeverity.HIGH
                || savedIncident.getSeverity() == IncidentSeverity.CRITICAL) {

            notificationService.createNotification(
                    savedIncident
            );
        }


        return savedIncident;
    }


    // =========================================================
    // GET ALL INCIDENTS
    // =========================================================

    public List<Incident> getAllIncidents() {

        return incidentRepository.findAll();
    }


    // =========================================================
    // FIND OPEN INCIDENT
    // =========================================================

    public Optional<Incident> findOpenIncident(
            String endpoint
    ) {

        return incidentRepository.findByEndpointAndStatus(
                endpoint,
                IncidentStatus.OPEN
        );
    }


    // =========================================================
    // UPDATE INCIDENT STATUS
    // =========================================================

    public Incident updateStatus(
            String id,
            IncidentStatus status
    ) {

        // 1. Find incident
        Incident incident =
                incidentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Incident not found"
                                )
                        );


        // 2. Store old status
        IncidentStatus oldStatus =
                incident.getStatus();


        // 3. Update status
        incident.setStatus(status);

        incident.setUpdatedAt(
                LocalDateTime.now()
        );


        // 4. Save updated incident
        Incident updatedIncident =
                incidentRepository.save(incident);


        // 5. Delete old Redis cache
        String key = "incident:" + id;

        redisService.delete(key);


        // 6. Add timeline entry
        incidentTimelineService.addTimeline(
                updatedIncident.getId(),
                "STATUS_CHANGED",
                "Incident status changed from "
                        + oldStatus
                        + " to "
                        + status
        );


        return updatedIncident;
    }


    // =========================================================
    // GET INCIDENT BY ID
    // =========================================================

    public Incident getIncidentById(String id) {

        String key = "incident:" + id;


        // 1. Check Redis cache
        Incident cachedIncident =
                redisService.get(
                        key,
                        Incident.class
                );


        // 2. Cache HIT
        if (cachedIncident != null) {

            System.out.println("CACHE HIT");

            return cachedIncident;
        }


        // 3. Cache MISS
        System.out.println("CACHE MISS");


        // 4. Get from MongoDB
        Incident incident =
                incidentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Incident not found"
                                )
                        );


        // 5. Store in Redis
        redisService.set(
                key,
                incident,
                10
        );


        return incident;
    }


    // =========================================================
    // INCIDENT SUMMARY
    // =========================================================

    public IncidentSummaryDTO getIncidentSummary() {

        // Total incidents
        long totalIncidents =
                incidentRepository.count();


        // Status counts
        long openIncidents =
                incidentRepository.countByStatus(
                        IncidentStatus.OPEN
                );

        long inProgressIncidents =
                incidentRepository.countByStatus(
                        IncidentStatus.IN_PROGRESS
                );

        long resolvedIncidents =
                incidentRepository.countByStatus(
                        IncidentStatus.RESOLVED
                );


        // Severity counts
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


        // Return summary
        return new IncidentSummaryDTO(
                totalIncidents,
                openIncidents,
                inProgressIncidents,
                resolvedIncidents,
                lowSeverityIncidents,
                mediumSeverityIncidents,
                highSeverityIncidents,
                criticalSeverityIncidents
        );
    }

    public List<Incident> getIncidentsBySeverity(
            IncidentSeverity severity
    ) {
        return incidentRepository.findBySeverity(severity);
    }


}