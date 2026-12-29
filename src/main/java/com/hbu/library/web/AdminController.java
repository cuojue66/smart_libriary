package com.hbu.library.web;

import com.hbu.library.domain.ConfigItem;
import com.hbu.library.mapper.ConfigMapper;
import com.hbu.library.service.ReaderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * 管理员：系统参数维护、借阅证状态管理。
 */
@Controller
public class AdminController {

    private final ConfigMapper configMapper;
    private final ReaderService readerService;

    public AdminController(ConfigMapper configMapper, ReaderService readerService) {
        this.configMapper = configMapper;
        this.readerService = readerService;
    }

    @GetMapping("/admin/config")
    public String config(Model model) {
        List<ConfigItem> items = configMapper.findAll();
        model.addAttribute("items", items);
        return "admin-config";
    }

    @PostMapping("/admin/config")
    public String saveConfig(@RequestParam String configKey,
                             @RequestParam String configValue,
                             RedirectAttributes ra) {
        configMapper.update(configKey, configValue.trim());
        ra.addFlashAttribute("success", "参数 " + configKey + " 已更新为 " + configValue);
        return "redirect:/admin/config";
    }

    @PostMapping("/admin/readers/{readerId}/status")
    public String updateReaderStatus(@PathVariable long readerId,
                                     @RequestParam String status,
                                     RedirectAttributes ra) {
        readerService.updateStatus(readerId, status);
        ra.addFlashAttribute("success", "借阅证状态已更新");
        return "redirect:/readers/" + readerId;
    }
}
