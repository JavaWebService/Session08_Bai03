package com.example.paymentgateway.dto;

public class TransactionResponse {

    private String message;
    private String transactionCode;
    private Double amount;
    private String currency;
    private String type;

    public TransactionResponse() {
    }

    public TransactionResponse(
            String message,
            String transactionCode,
            Double amount,
            String currency,
            String type
    ) {
        this.message = message;
        this.transactionCode = transactionCode;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public String getTransactionCode() {
        return transactionCode;
    }

    public Double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getType() {
        return type;
    }
}