package com.example.paymentgateway.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class RefundRequest {

    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(
            regexp = "^[A-Z0-9_-]{3,30}$",
            message = "Mã giao dịch chỉ được chứa chữ in hoa, số, dấu gạch dưới hoặc gạch ngang, độ dài 3-30 ký tự"
    )
    private String transactionCode;

    @Positive(message = "Số tiền hoàn phải lớn hơn 0")
    private Double amount;

    public RefundRequest() {
    }

    public String getTransactionCode() {
        return transactionCode;
    }

    public Double getAmount() {
        return amount;
    }

    public void setTransactionCode(String transactionCode) {
        this.transactionCode = transactionCode;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}