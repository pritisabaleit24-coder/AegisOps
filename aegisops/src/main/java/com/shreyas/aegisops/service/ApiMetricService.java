package com.shreyas.aegisops.service;

import com.shreyas.aegisops.entity.ApiMetric;
import com.shreyas.aegisops.repository.ApiMetricRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApiMetricService {

    @Autowired
    private ApiMetricRepository apiMetricRepository;

    public ApiMetric saveMetric(ApiMetric apiMetric) {
        return apiMetricRepository.save(apiMetric);
    }

    public List<ApiMetric> getAllMetrics() {
        return apiMetricRepository.findAll();
    }
}