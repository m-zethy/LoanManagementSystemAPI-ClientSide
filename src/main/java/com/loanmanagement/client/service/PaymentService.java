package com.loanmanagement.client.service;


// IMPORT PACKAGES ===== //
import com.loanmanagement.client.http.PaymentApi;
import com.loanmanagement.client.dto.PaymentResponse;


// IMPORT JACKSON LIBRARY ===== //
import com.fasterxml.jackson.core.JsonProcessingException;


// IMPORT JAVA LIBRARY ===== //
import javax.swing.*;
import java.math.BigDecimal;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ===== /
public class PaymentService {

    // VARIABLES ===== //
    private final PaymentApi paymentApi;

    private HashMap<Integer, PaymentResponse> paymentContainer;


    // CONSTRUCTOR ===== //
    public PaymentService(PaymentApi paymentApi) {

        this.paymentApi = paymentApi;
        paymentContainer = new HashMap<>();
    }


    // INITIALIZATION METHODS ===== //
    public CompletableFuture<Void> initializeLoanContainer() {

        return paymentApi.getAllPayments().thenAccept(response -> {

            response.forEach(paymentContainer::putIfAbsent);
        });
    }


    // ACCESS METHODS ===== //
    public HashMap<Integer, PaymentResponse> getPaymentContainer() {

        return paymentContainer;
    }

    public ArrayList<PaymentResponse> getAllPaymentsOrdered() {

        ArrayList<PaymentResponse> list = new ArrayList<>();
        HashMap<Integer, PaymentResponse> allPayments = getPaymentContainer();

        for (PaymentResponse payment : allPayments.values()) {

            if (payment == null) continue;

            list.add(payment);
        }

        return list;
    }


    // CREATE METHOD ===== //
    public CompletableFuture<PaymentResponse> createPayment(
            String paymentTitle,
            int paymentLoanId,
            BigDecimal paymentAmount,
            String paymentMethod
    ) throws JsonProcessingException {

        paymentTitleValidator(paymentTitle);
        paymentLoanAccountIDValidator(paymentLoanId);
        paymentAmountValidator(paymentAmount);
        paymentMethodValidator(paymentMethod);

        return paymentApi.insertPayment(
                paymentTitle,
                paymentLoanId,
                paymentAmount,
                paymentMethod
        ).thenApply(response -> {

            paymentContainer.put(response.getPaymentId(), response);

            return response;
        });
    }


    // DELETE METHODS ===== //
    public CompletableFuture<HttpResponse<String>> deletePayment(int paymentId) {

        return paymentApi.deletePayment(paymentId).thenApply(response -> {

            return response;
        });
    }


    // VALIDATOR METHODS ==================================================== //
    private void paymentTitleValidator(String paymentTitle_temp) {

        if (paymentTitle_temp == null || paymentTitle_temp.isBlank()) {

            throw new IllegalArgumentException("Payment title cannot be empty.");
        }
    }

    private void paymentLoanAccountIDValidator(int paymentLoanAccountID_temp){

        if (paymentLoanAccountID_temp < 2100001 && paymentLoanAccountID_temp > 2199999) {

            throw new IllegalArgumentException("Invalid loan account ID.");
        }
    }

    private void paymentAmountValidator(BigDecimal paymentAmount_temp) {

        if (paymentAmount_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Amount inputted must be greater than zero.");
        }
    }

    private void paymentMethodValidator(String paymentMethod_temp) {

        if (paymentMethod_temp == null || paymentMethod_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!paymentMethod_temp.toLowerCase().contains("cash") &&
                !paymentMethod_temp.toLowerCase().contains("bank") &&
                !paymentMethod_temp.toLowerCase().contains("check")
        ) {

            throw new IllegalArgumentException("Chosen payment method is invalid.");
        }
    }

}
