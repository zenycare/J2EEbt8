package com.example.KiemTra.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String path = request.getRequestURI();
        HttpSession session = request.getSession();

        // Kiểm tra route /admin/** - chỉ ADMIN
        if (path.startsWith("/admin")) {
            Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");
            if (isAdmin == null || !isAdmin) {
                response.sendRedirect("/login");
                return false;
            }
        }

        // Kiểm tra route /enroll/** - chỉ STUDENT (không phải ADMIN)
        if (path.startsWith("/enroll")) {
            Object userId = session.getAttribute("userId");
            if (userId == null) {
                response.sendRedirect("/login");
                return false;
            }

            Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");
            if (isAdmin != null && isAdmin) {
                response.sendRedirect("/admin/courses");
                return false;
            }
        }

        return true;
    }
}
