package com.shreyas.aegisops.interceptor;

import com.shreyas.aegisops.entity.ApiMetric;
import com.shreyas.aegisops.service.ApiMetricService;

import com.shreyas.aegisops.service.FailureDetectionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Component
public class ApiMonitoringInterceptor implements HandlerInterceptor {

    @Autowired
    private ApiMetricService apiMetricService;
    @Autowired
    FailureDetectionService failureDetectionService;

    private static final String START_TIME = "apiStartTime";

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) {

        // Start timer
        request.setAttribute(
                START_TIME,
                System.currentTimeMillis()
        );

        return true;
    }

    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex
    ) {

        Long startTime =
                (Long) request.getAttribute(START_TIME);

        if (startTime == null) {
            return;
        }

        // Calculate response time
        long responseTime =
                System.currentTimeMillis() - startTime;

        // Create metric
        ApiMetric metric = new ApiMetric();

        metric.setEndpoint(request.getRequestURI());
        metric.setMethod(request.getMethod());
        metric.setStatusCode(response.getStatus());
        metric.setResponseTime(responseTime);
        metric.setTimestamp(LocalDateTime.now());

        // Save to MongoDB
        apiMetricService.saveMetric(metric);
        failureDetectionService.analyzeMetric(metric);
    }
}