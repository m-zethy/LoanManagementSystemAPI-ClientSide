package com.loanmanagement.client.dto;


// IMPORT JAVA LIBRARY ===== //
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDateTime;


// MAIN CLASS ===== //
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PaymentRequest {

    // VARIABLES ===== /
    private String paymentTitle;
    private Integer paymentLoanId;
    private BigDecimal paymentAmount;
    private String paymentMethod;


    // CONSTRUCTORS ===== //
    public PaymentRequest() {}

    public PaymentRequest(
            String paymentTitle,
            Integer paymentLoanId,
            BigDecimal paymentAmount,
            String paymentMethod
    ) {

        this.paymentTitle = paymentTitle;
        this.paymentLoanId = paymentLoanId;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
    }


    // METHODS ===== //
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
}
