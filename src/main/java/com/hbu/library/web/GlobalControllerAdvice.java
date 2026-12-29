package com.hbu.library.web;

import com.hbu.library.security.LoginUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * 向所有页面注入当前登录用户。
 */
@ControllerAdvice
public class GlobalControllerAdvice {

    @ModelAttribute
    public void addLoginUser(Model model,
                             @AuthenticationPrincipal LoginUserDetails loginUser) {
        if (loginUser != null) {
            model.addAttribute("loginUser", loginUser);
        }
    }
}
