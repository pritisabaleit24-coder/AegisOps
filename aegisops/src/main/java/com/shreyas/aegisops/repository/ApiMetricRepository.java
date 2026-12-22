package com.shreyas.aegisops.repository;

import com.shreyas.aegisops.dto.EndpointFailureDTO;
import com.shreyas.aegisops.dto.SlowEndpointDTO;
import com.shreyas.aegisops.entity.ApiMetric;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ApiMetricRepository
        extends MongoRepository<ApiMetric, String> {

    long countByStatusCodeGreaterThanEqual(int statusCode);

    long countByStatusCodeBetween(
            int startStatus,
            int endStatus
    );

    @Aggregation("""
    {
        $group: {
            _id: null,
            averageResponseTime: {
                $avg: "$responseTime"
            }
        }
    }
""")
    Double findAverageResponseTime();

    @Aggregation(pipeline = {
            "{ '$match': { 'statusCode': { '$gte': 400 } } }",

            "{ '$group': { " +
                    "    '_id': '$endpoint', " +
                    "    'failureCount': { '$sum': 1 } " +
                    "} }",

            "{ '$project': { " +
                    "    '_id': 0, " +
                    "    'endpoint': '$_id', " +
                    "    'failureCount': 1 " +
                    "} }",

            "{ '$sort': { 'failureCount': -1 } }"
    })
    List<EndpointFailureDTO> findMostFailingEndpoints();


    @Aggregation(pipeline = {
            "{ '$group': { " +
                    "    '_id': '$endpoint', " +
                    "    'averageResponseTime': { '$avg': '$responseTime' } " +
                    "} }",

            "{ '$sort': { 'averageResponseTime': -1 } }"
    })
    List<SlowEndpointDTO> findSlowestEndpoints();

    @Query("{ 'timestamp': { '$gte': ?0 } }")
    List<ApiMetric> findMetricsSince(LocalDateTime startTime);
}