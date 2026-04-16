package com.exercise.exercise.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
/**
 * Điều khiển đổi giao diện Light/Dark và đọc cấu hình đã lưu trong cookie.
 */
@Controller
public class ThemeController {
    private static final String THEME_COOKIE_NAME = "theme";
    private static final int THEME_COOKIE_MAX_AGE_SECONDS = 30 * 24 * 60 * 60;
    @GetMapping("/")
    public String showHome(
            @CookieValue(value = THEME_COOKIE_NAME, defaultValue = "light") String themeFromCookie, Model model) {
        //  Đọc cookie người dùng gửi lên và chuẩn hóa về giá trị an toàn.
        String safeTheme = normalizeTheme(themeFromCookie);
        // Đổi sang cờ boolean để view xử lý hiển thị dễ hơn.
        boolean isDarkMode = "dark".equals(safeTheme);
        // Đưa dữ liệu đã lọc vào model, không dùng dữ liệu thô từ cookie.
        model.addAttribute("isDarkMode", isDarkMode);
        model.addAttribute("currentTheme", safeTheme);
        return "index";
    }
    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        // Chỉ cho phép light/dark, dữ liệu lạ sẽ trả về light.
        String safeTheme = normalizeTheme(theme);

        Cookie themeCookie = new Cookie(THEME_COOKIE_NAME, safeTheme);
        // Cấu hình cookie sống 30 ngày, áp dụng toàn site.
        themeCookie.setMaxAge(THEME_COOKIE_MAX_AGE_SECONDS);
        themeCookie.setPath("/");
        // HttpOnly giúp JavaScript document.cookie không đọc được cookie này.
        themeCookie.setHttpOnly(true);
        response.addCookie(themeCookie);

        return "redirect:/";
    }
    private String normalizeTheme(String rawTheme) {
        // Whitelist giá trị để tránh cookie/request bị sửa gây lỗi logic.
        return "dark".equalsIgnoreCase(rawTheme) ? "dark" : "light";
    }
}
