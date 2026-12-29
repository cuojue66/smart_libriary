package com.hbu.library.web;

import com.hbu.library.service.ReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("stats", reportService.dashboard());
        model.addAttribute("monthly", reportService.monthly());
        model.addAttribute("bookRank", reportService.bookRank());
        model.addAttribute("categoryStats", reportService.categoryStats());
        model.addAttribute("topReaders", reportService.topReaders());
        model.addAttribute("fineStats", reportService.fineStats());
        return "reports";
    }
}
