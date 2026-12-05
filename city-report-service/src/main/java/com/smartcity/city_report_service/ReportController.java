package com.smartcity.city_report_service;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReportController {

    private final ReportRepository reportRepository;

    // Inject Repository only (No WebClient needed anymore)
    public ReportController(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;

        // VISION: "My Alerts" - Incidents Data
        // We populate the DB with citizen reports
        if (reportRepository.count() == 0) {
            reportRepository.save(new Report("Broken Traffic Light at Main St", "OPEN"));
            reportRepository.save(new Report("Deep Pothole on 5th Ave", "IN_PROGRESS"));
            reportRepository.save(new Report("Illegal Dumping in Park A", "OPEN"));
        }
    }

    // PURE DATA ENDPOINT
    // The new Orchestrator (Service 5) will call this to populate the "My Alerts" card.
    @GetMapping("/reports")
    public List<Report> getReports() {
        return reportRepository.findAll();
    }
    // ENABLE REPORTING INCIDENTS
    @PostMapping("/reports")
    public Report createReport(@RequestBody Report newReport) {
        newReport.setStatus("OPEN"); // Default status
        return reportRepository.save(newReport);
    }
}