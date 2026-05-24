package com.example.MiniMart.Dashboard;

import com.example.MiniMart.dto.DashboardStatsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/stats")
    public DashboardStatsDTO stats(@RequestParam(defaultValue = "5") int threshold) {
        return dashboardService.getStats(threshold);
    }
}
