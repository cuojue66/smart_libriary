package com.hbu.library.web;

import com.hbu.library.domain.ReaderRow;
import com.hbu.library.mapper.FineMapper;
import com.hbu.library.mapper.LoanMapper;
import com.hbu.library.mapper.ReservationMapper;
import com.hbu.library.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReaderController {

    private final ReaderService readerService;
    private final LoanMapper loanMapper;
    private final FineMapper fineMapper;
    private final ReservationMapper reservationMapper;

    public ReaderController(ReaderService readerService, LoanMapper loanMapper,
                            FineMapper fineMapper, ReservationMapper reservationMapper) {
        this.readerService = readerService;
        this.loanMapper = loanMapper;
        this.fineMapper = fineMapper;
        this.reservationMapper = reservationMapper;
    }

    @GetMapping("/readers")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("readers", readerService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "readers";
    }

    @GetMapping("/readers/{readerId}")
    public String detail(@PathVariable long readerId, Model model) {
        ReaderRow reader = readerService.findById(readerId);
        if (reader == null) {
            return "redirect:/readers";
        }
        model.addAttribute("reader", reader);
        model.addAttribute("activeLoans", loanMapper.findActiveByReader(readerId));
        model.addAttribute("historyLoans", loanMapper.findByReader(readerId));
        model.addAttribute("fines", fineMapper.findByReader(readerId));
        model.addAttribute("reservations", reservationMapper.findByReader(readerId));
        return "reader-detail";
    }
}
