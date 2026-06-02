package com.example.paymentgateway.aspect;

import com.example.paymentgateway.exception.SecurityBusinessException;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    private final HttpServletRequest request;

    public OtpSecurityAspect(HttpServletRequest request) {
        this.request = request;
    }

    @Before("@annotation(com.example.paymentgateway.annotation.RequireOtp)")
    public void checkOtp() {
        String otp = request.getHeader("X-OTP");

        if (otp == null || otp.isBlank()) {
            throw new SecurityBusinessException("Thiếu mã OTP trong header X-OTP.");
        }

        if (!VALID_OTP.equals(otp)) {
            throw new SecurityBusinessException("OTP không hợp lệ. Giao dịch bị từ chối.");
        }
    }
}