package com.shreyas.aegisops.repository;

import com.shreyas.aegisops.entity.Incident;
import com.shreyas.aegisops.enums.IncidentSeverity;
import com.shreyas.aegisops.enums.IncidentStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IncidentRepository
        extends MongoRepository<Incident, String> {

    Optional<Incident> findByEndpointAndStatus(
            String endpoint,
            IncidentStatus status
    );

    long countByStatus(IncidentStatus status);

    long countBySeverity(IncidentSeverity severity);
    List<Incident> findBySeverity(IncidentSeverity severity);
}