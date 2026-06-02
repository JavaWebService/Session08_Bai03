package com.example.paymentgateway.controller;

import com.example.paymentgateway.dto.*;
import com.example.paymentgateway.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/domestic")
    public ResponseEntity<TransactionResponse> processDomesticPayment(
            @Valid @RequestBody DomesticPaymentRequest request
    ) {
        TransactionResponse response = paymentService.processDomesticPayment(
                request.getAmount(),
                request.getCurrency()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/international")
    public ResponseEntity<TransactionResponse> processInternationalPayment(
            @RequestHeader(value = "X-OTP", required = false) String otp,
            @Valid @RequestBody InternationalPaymentRequest request
    ) {
        TransactionResponse response = paymentService.processInternationalPayment(
                request.getAmount(),
                request.getCurrency()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refund")
    public ResponseEntity<TransactionResponse> processRefund(
            @RequestHeader(value = "X-Role", required = false) String role,
            @Valid @RequestBody RefundRequest request
    ) {
        TransactionResponse response = paymentService.processRefund(
                request.getTransactionCode(),
                request.getAmount()
        );

        return ResponseEntity.ok(response);
    }
}