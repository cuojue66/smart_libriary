package com.hbu.library.web;

import com.hbu.library.domain.OperationResult;
import com.hbu.library.domain.ReservationRow;
import com.hbu.library.mapper.ReservationMapper;
import com.hbu.library.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ReservationController {

    private final ReservationMapper reservationMapper;
    private final ReservationService reservationService;

    public ReservationController(ReservationMapper reservationMapper,
                                 ReservationService reservationService) {
        this.reservationMapper = reservationMapper;
        this.reservationService = reservationService;
    }

    @GetMapping("/reservations")
    public String list(Model model) {
        model.addAttribute("reservations", reservationMapper.findAll());
        return "reservations";
    }

    @PostMapping("/reservations/{reservationId}/cancel")
    public String cancel(@PathVariable long reservationId, RedirectAttributes ra) {
        ReservationRow row = reservationMapper.findById(reservationId);
        if (row == null) {
            ra.addFlashAttribute("error", "预约记录不存在");
            return "redirect:/reservations";
        }
        OperationResult result = reservationService.cancel(reservationId, row.getReaderId());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/reservations";
    }
}
