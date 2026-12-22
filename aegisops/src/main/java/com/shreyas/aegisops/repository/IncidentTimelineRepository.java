package com.shreyas.aegisops.repository;

import com.shreyas.aegisops.entity.IncidentTimeline;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface IncidentTimelineRepository
        extends MongoRepository<IncidentTimeline, String> {

    List<IncidentTimeline> findByIncidentIdOrderByTimestampAsc(String incidentId);
}