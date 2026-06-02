package com.example.paymentgateway.aspect;

import com.example.paymentgateway.exception.SecurityBusinessException;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ManagerApprovalAspect {

    private final HttpServletRequest request;

    public ManagerApprovalAspect(HttpServletRequest request) {
        this.request = request;
    }

    @Before("@annotation(com.example.paymentgateway.annotation.RequireManagerApproval)")
    public void checkManagerRole() {
        String role = request.getHeader("X-Role");

        if (role == null || role.isBlank()) {
            throw new SecurityBusinessException("Thiếu quyền người dùng trong header X-Role.");
        }

        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityBusinessException("Chỉ MANAGER mới được phép hoàn tiền giao dịch.");
        }
    }
}