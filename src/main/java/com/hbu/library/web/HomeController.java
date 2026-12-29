package com.hbu.library.web;

import com.hbu.library.domain.ReaderRow;
import com.hbu.library.mapper.LoanMapper;
import com.hbu.library.mapper.NoticeMapper;
import com.hbu.library.mapper.ReservationMapper;
import com.hbu.library.security.LoginUserDetails;
import com.hbu.library.service.ReaderService;
import com.hbu.library.service.ReportService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ReportService reportService;
    private final ReaderService readerService;
    private final LoanMapper loanMapper;
    private final NoticeMapper noticeMapper;
    private final ReservationMapper reservationMapper;

    public HomeController(ReportService reportService,
                          ReaderService readerService,
                          LoanMapper loanMapper,
                          NoticeMapper noticeMapper,
                          ReservationMapper reservationMapper) {
        this.reportService = reportService;
        this.readerService = readerService;
        this.loanMapper = loanMapper;
        this.noticeMapper = noticeMapper;
        this.reservationMapper = reservationMapper;
    }

    @GetMapping("/")
    public String index(Model model, @AuthenticationPrincipal LoginUserDetails loginUser) {
        if (loginUser.isReader()) {
            ReaderRow reader = readerService.findById(loginUser.getId());
            model.addAttribute("reader", reader);
            model.addAttribute("activeLoans", loanMapper.findActiveByReader(loginUser.getId()));
            model.addAttribute("reservations", reservationMapper.findByReader(loginUser.getId()));
            model.addAttribute("notices", noticeMapper.findLatest(loginUser.getId(), 5));
            return "dashboard-reader";
        }
        model.addAttribute("stats", reportService.dashboard());
        model.addAttribute("recentLoans", loanMapper.findRecent(10));
        model.addAttribute("overdueLoans", loanMapper.findOverdue());
        return "dashboard";
    }
}
