package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.entity.ApiMetric;
import com.shreyas.aegisops.service.ApiMetricService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metrics")
public class ApiMetricController {

    @Autowired
    private ApiMetricService apiMetricService;

    @PostMapping
    public ApiMetric saveMetric(@RequestBody ApiMetric apiMetric) {
        return apiMetricService.saveMetric(apiMetric);
        
    }

    @GetMapping
    public List<ApiMetric> getAllMetrics() {
        return apiMetricService.getAllMetrics();
    }
}