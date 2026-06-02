package com.example.paymentgateway.service;

import com.example.paymentgateway.annotation.RequireManagerApproval;
import com.example.paymentgateway.annotation.RequireOtp;
import com.example.paymentgateway.dto.TransactionResponse;
import com.example.paymentgateway.entity.Transaction;
import com.example.paymentgateway.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public PaymentService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public TransactionResponse processDomesticPayment(Double amount, String currency) {
        Transaction transaction = createTransaction(amount, currency, "DOMESTIC_PAYMENT");

        return new TransactionResponse(
                "Thanh toán nội địa thành công.",
                transaction.getTransactionCode(),
                transaction.getAmount(),
                transaction.getCurrency(),
                transaction.getType()
        );
    }

    @RequireOtp
    public TransactionResponse processInternationalPayment(Double amount, String currency) {
        Transaction transaction = createTransaction(amount, currency, "INTERNATIONAL_PAYMENT");

        return new TransactionResponse(
                "Thanh toán quốc tế thành công.",
                transaction.getTransactionCode(),
                transaction.getAmount(),
                transaction.getCurrency(),
                transaction.getType()
        );
    }

    @RequireManagerApproval
    public TransactionResponse processRefund(String transactionCode, Double amount) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode(transactionCode);
        transaction.setAmount(amount);
        transaction.setCurrency("UNKNOWN");
        transaction.setType("REFUND");

        Transaction savedTransaction = transactionRepository.save(transaction);

        return new TransactionResponse(
                "Hoàn tiền giao dịch thành công.",
                savedTransaction.getTransactionCode(),
                savedTransaction.getAmount(),
                savedTransaction.getCurrency(),
                savedTransaction.getType()
        );
    }

    private Transaction createTransaction(Double amount, String currency, String type) {
        Transaction transaction = new Transaction();
        transaction.setTransactionCode("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        transaction.setAmount(amount);
        transaction.setCurrency(currency);
        transaction.setType(type);

        return transactionRepository.save(transaction);
    }
}