package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.dto.DashboardStatsDTO;
import com.shreyas.aegisops.dto.EndpointFailureDTO;
import com.shreyas.aegisops.dto.IncidentSummaryDTO;
import com.shreyas.aegisops.dto.SlowEndpointDTO;
import com.shreyas.aegisops.enums.TimeRange;
import com.shreyas.aegisops.service.DashboardService;
import com.shreyas.aegisops.service.IncidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Autowired
    private IncidentService incidentService;

//    @GetMapping("/stats")
//    public DashboardStatsDTO getDashboardStats() {
//
//        return dashboardService.getDashboardStats();
//    }

    @GetMapping("/failures")
    public List<EndpointFailureDTO> getMostFailingEndpoints() {

        return dashboardService.getMostFailingEndpoints();
    }

    @GetMapping("/slowest")
    public List<SlowEndpointDTO> getSlowestEndpoints() {

        return dashboardService.getSlowestEndpoints();
    }
    @GetMapping("/stats")
    public DashboardStatsDTO getStats(
            @RequestParam TimeRange range
    ) {

        return dashboardService.getStatsByTimeRange(range);
    }


}