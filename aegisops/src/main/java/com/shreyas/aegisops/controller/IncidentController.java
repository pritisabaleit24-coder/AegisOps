package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.dto.IncidentSummaryDTO;
import com.shreyas.aegisops.entity.Incident;
import com.shreyas.aegisops.entity.IncidentTimeline;
import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import com.shreyas.aegisops.service.IncidentService;
import com.shreyas.aegisops.service.IncidentTimelineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    @Autowired
    private IncidentService incidentService;

    @PostMapping
    public Incident createIncident(@RequestBody Incident incident) {
        return incidentService.createIncident(incident);
    }

    @GetMapping
    public List<Incident> getAllIncidents() {
        return incidentService.getAllIncidents();
    }

    @PutMapping("/{id}/status")
    public Incident updateStatus(
            @PathVariable String id,
            @RequestParam IncidentStatus status
    ) {

        return incidentService.updateStatus(id, status);
    }

    @Autowired
    private IncidentTimelineService incidentTimelineService;

    @GetMapping("/{id}/timeline")
    public List<IncidentTimeline> getIncidentTimeline(
            @PathVariable String id
    ) {
        return incidentTimelineService.getTimeline(id);
    }
    @GetMapping("/{id}")
    public Incident getIncidentById(
            @PathVariable String id
    ) {
        return incidentService.getIncidentById(id);
    }

    @GetMapping("/summary")
    public IncidentSummaryDTO getIncidentSummary() {

        return incidentService.getIncidentSummary();
    }
    @GetMapping("/severity/{severity}")
    public List<Incident> getIncidentsBySeverity(
            @PathVariable IncidentSeverity severity
    ) {
        return incidentService.getIncidentsBySeverity(severity);
    }

}