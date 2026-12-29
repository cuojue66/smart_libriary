package com.hbu.library.web;

import com.hbu.library.domain.OperationResult;
import com.hbu.library.domain.ReaderRow;
import com.hbu.library.mapper.FineMapper;
import com.hbu.library.mapper.LoanMapper;
import com.hbu.library.mapper.NoticeMapper;
import com.hbu.library.mapper.ReservationMapper;
import com.hbu.library.security.LoginUserDetails;
import com.hbu.library.service.CirculationService;
import com.hbu.library.service.FineService;
import com.hbu.library.service.ReaderService;
import com.hbu.library.service.ReservationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 读者个人中心：我的借阅、续借、预约、缴费。
 */
@Controller
@RequestMapping("/me")
public class MyController {

    private final ReaderService readerService;
    private final LoanMapper loanMapper;
    private final FineMapper fineMapper;
    private final ReservationMapper reservationMapper;
    private final NoticeMapper noticeMapper;
    private final CirculationService circulationService;
    private final ReservationService reservationService;
    private final FineService fineService;

    public MyController(ReaderService readerService, LoanMapper loanMapper,
                        FineMapper fineMapper, ReservationMapper reservationMapper,
                        NoticeMapper noticeMapper, CirculationService circulationService,
                        ReservationService reservationService, FineService fineService) {
        this.readerService = readerService;
        this.loanMapper = loanMapper;
        this.fineMapper = fineMapper;
        this.reservationMapper = reservationMapper;
        this.noticeMapper = noticeMapper;
        this.circulationService = circulationService;
        this.reservationService = reservationService;
        this.fineService = fineService;
    }

    @GetMapping("/loans")
    public String loans(Model model, @AuthenticationPrincipal LoginUserDetails loginUser) {
        long readerId = loginUser.getId();
        ReaderRow reader = readerService.findById(readerId);
        model.addAttribute("reader", reader);
        model.addAttribute("activeLoans", loanMapper.findActiveByReader(readerId));
        model.addAttribute("historyLoans", loanMapper.findByReader(readerId));
        model.addAttribute("fines", fineMapper.findByReader(readerId));
        model.addAttribute("reservations", reservationMapper.findByReader(readerId));
        model.addAttribute("notices", noticeMapper.findLatest(readerId, 10));
        return "my-loans";
    }

    @PostMapping("/renew/{loanId}")
    public String renew(@PathVariable long loanId,
                        @AuthenticationPrincipal LoginUserDetails loginUser,
                        RedirectAttributes ra) {
        OperationResult result = circulationService.renew(loanId, loginUser.getId());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/me/loans";
    }

    @PostMapping("/reserve/{bookId}")
    public String reserve(@PathVariable long bookId,
                          @AuthenticationPrincipal LoginUserDetails loginUser,
                          RedirectAttributes ra) {
        OperationResult result = reservationService.reserve(loginUser.getUsername(), bookId);
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/me/loans";
    }

    @PostMapping("/cancel/{reservationId}")
    public String cancel(@PathVariable long reservationId,
                         @AuthenticationPrincipal LoginUserDetails loginUser,
                         RedirectAttributes ra) {
        OperationResult result = reservationService.cancel(reservationId, loginUser.getId());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/me/loans";
    }

    @PostMapping("/pay/{fineId}")
    public String pay(@PathVariable long fineId,
                      @AuthenticationPrincipal LoginUserDetails loginUser,
                      RedirectAttributes ra) {
        OperationResult result = fineService.pay(fineId, loginUser.getId(), null);
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/me/loans";
    }
}
