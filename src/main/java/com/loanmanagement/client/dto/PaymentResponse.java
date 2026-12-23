package com.loanmanagement.client.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponse {

    private Integer paymentId;
    private String paymentTitle;
    private Integer paymentLoanId;
    private BigDecimal paymentAmount;
    private String paymentMethod;
    private LocalDateTime paymentDateOfCreation;
    private LocalDateTime paymentLatestUpdate;

    public PaymentResponse() {}

    public PaymentResponse(
            Integer paymentId,
            String paymentTitle,
            Integer paymentLoanId,
            BigDecimal paymentAmount,
            String paymentMethod,
            LocalDateTime paymentDateOfCreation,
            LocalDateTime paymentLatestUpdate
    ) {

        this.paymentId = paymentId;
        this.paymentTitle = paymentTitle;
        this.paymentLoanId = paymentLoanId;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
        this.paymentDateOfCreation = paymentDateOfCreation;
        this.paymentLatestUpdate = paymentLatestUpdate;
    }

    public Integer getPaymentId() {

        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {

        this.paymentId = paymentId;
    }

    public String getPaymentTitle() {

        return paymentTitle;
    }

    public void setPaymentTitle(String paymentTitle) {

        this.paymentTitle = paymentTitle;
    }

    public Integer getPaymentLoanId() {

        return paymentLoanId;
    }

    public void setPaymentLoanId(Integer paymentLoanId) {

        this.paymentLoanId = paymentLoanId;
    }

    public BigDecimal getPaymentAmount() {

        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {

        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMethod() {

        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {

        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getPaymentDateOfCreation() {

        return paymentDateOfCreation;
    }

    public void setPaymentDateOfCreation(LocalDateTime paymentDateOfCreation) {

        this.paymentDateOfCreation = paymentDateOfCreation;
    }

    public LocalDateTime getPaymentLatestUpdate() {

        return paymentLatestUpdate;
    }

    public void setPaymentLatestUpdate(LocalDateTime paymentLatestUpdate) {

        this.paymentLatestUpdate = paymentLatestUpdate;
    }
}
