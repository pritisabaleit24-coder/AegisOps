package com.shreyas.aegisops.service;

import com.shreyas.aegisops.entity.IncidentTimeline;
import com.shreyas.aegisops.repository.IncidentTimelineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidentTimelineService {

    @Autowired
    private IncidentTimelineRepository incidentTimelineRepository;

    // Create timeline event
    public IncidentTimeline addTimeline(
            String incidentId,
            String action,
            String message
    ) {

        IncidentTimeline timeline = new IncidentTimeline();

        timeline.setIncidentId(incidentId);
        timeline.setAction(action);
        timeline.setMessage(message);
        timeline.setTimestamp(LocalDateTime.now());

        return incidentTimelineRepository.save(timeline);
    }

    // Get timeline of an incident
    public List<IncidentTimeline> getTimeline(String incidentId) {

        return incidentTimelineRepository
                .findByIncidentIdOrderByTimestampAsc(incidentId);
    }
}