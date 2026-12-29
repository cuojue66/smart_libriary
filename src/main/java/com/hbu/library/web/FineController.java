package com.hbu.library.web;

import com.hbu.library.domain.OperationResult;
import com.hbu.library.mapper.FineMapper;
import com.hbu.library.security.LoginUserDetails;
import com.hbu.library.service.FineService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FineController {

    private final FineMapper fineMapper;
    private final FineService fineService;

    public FineController(FineMapper fineMapper, FineService fineService) {
        this.fineMapper = fineMapper;
        this.fineService = fineService;
    }

    @GetMapping("/fines")
    public String list(Model model) {
        model.addAttribute("fines", fineMapper.findAll());
        return "fines";
    }

    @PostMapping("/fines/{fineId}/pay")
    public String pay(@PathVariable long fineId,
                      @AuthenticationPrincipal LoginUserDetails loginUser,
                      RedirectAttributes ra) {
        OperationResult result = fineService.pay(fineId, null, loginUser.getId().intValue());
        ra.addFlashAttribute(result.isSuccess() ? "success" : "error", result.getMessage());
        return "redirect:/fines";
    }
}
