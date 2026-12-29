package com.hbu.library.web;

import com.hbu.library.domain.OperationResult;
import com.hbu.library.mapper.LoanMapper;
import com.hbu.library.security.LoginUserDetails;
import com.hbu.library.service.CirculationService;
import com.hbu.library.service.ReportService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

/**
 * 借还台：馆员办理借书、还书、续借与遗失登记。
 */
@Controller
public class CirculationController {

    private final CirculationService circulationService;
    private final LoanMapper loanMapper;
    private final ReportService reportService;

    public CirculationController(CirculationService circulationService,
                                 LoanMapper loanMapper,
                                 ReportService reportService) {
        this.circulationService = circulationService;
        this.loanMapper = loanMapper;
        this.reportService = reportService;
    }

    @GetMapping("/circulation")
    public String desk(Model model) {
        Map<String, Object> stats = reportService.dashboard();
        model.addAttribute("stats", stats);
        model.addAttribute("recentLoans", loanMapper.findRecent(12));
        model.addAttribute("overdueLoans", loanMapper.findOverdue());
        return "circulation";
    }

    @PostMapping("/circulation/borrow")
    public String borrow(@RequestParam String cardNo,
                         @RequestParam String barcode,
                         @AuthenticationPrincipal LoginUserDetails loginUser,
                         RedirectAttributes ra) {
        OperationResult result = circulationService.borrow(cardNo.trim(), barcode.trim(),
                loginUser.getId().intValue());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/circulation";
    }

    @PostMapping("/circulation/return")
    public String returnBook(@RequestParam String barcode,
                             @AuthenticationPrincipal LoginUserDetails loginUser,
                             RedirectAttributes ra) {
        OperationResult result = circulationService.returnBook(barcode.trim(),
                loginUser.getId().intValue());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/circulation";
    }

    @PostMapping("/circulation/lost")
    public String lost(@RequestParam String barcode,
                       @AuthenticationPrincipal LoginUserDetails loginUser,
                       RedirectAttributes ra) {
        OperationResult result = circulationService.reportLost(barcode.trim(),
                loginUser.getId().intValue());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/circulation";
    }
}
