package com.loanmanagement.client.http;


// IMPORT PACKAGES =========================================================== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.loanmanagement.client.dto.LoanRequest;
import com.loanmanagement.client.dto.LoanResponse;
import com.loanmanagement.client.dto.PaymentRequest;
import com.loanmanagement.client.dto.PaymentResponse;


// IMPORT JAVA LIBRARY ======================================================= //
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ================================================================ //
public class PaymentApi {

    // MAIN VARIABLES ======================================================== //
    private final ApiClient apiClient;


    // CONSTRUCTOR =========================================================== //
    public PaymentApi(ApiClient apiClient) {

        this.apiClient = apiClient;
    }


    // GETTER METHODS ======================================================== //
    public CompletableFuture<HashMap<Integer, PaymentResponse>> getAllPayments() {

        HttpRequest httpRequest = apiClient.createGetRequest("/api/payments");

        return apiClient.sendAsyncRequest(httpRequest)
                .thenApply(response -> {

                    ObjectMapper objectMapper = new ObjectMapper();
                    objectMapper.registerModule(new JavaTimeModule());
                    List<PaymentResponse> paymentsRetrieved;

                    try {

                        paymentsRetrieved = objectMapper.readValue(
                                response.body(),
                                new TypeReference<List<PaymentResponse>>() {}
                        );
                    } catch (JsonProcessingException e) {

                        throw new RuntimeException(e);
                    }

                    HashMap<Integer, PaymentResponse> paymentContainer = new HashMap<>();

                    for (PaymentResponse payment : paymentsRetrieved) {

                        paymentContainer.put(payment.getPaymentId(), payment);
                    }

                    return paymentContainer;
                });
    }

    public CompletableFuture<PaymentResponse> getPayment(int paymentId) {

        HttpRequest httpRequest = apiClient.createGetRequest("api/payments/" + paymentId);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());

            try {

                return objectMapper.readValue(
                        response.body(),
                        PaymentResponse.class
                );
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }
        });
    }


    // CREATE & DELETE METHODS =============================================== //
    public CompletableFuture<PaymentResponse> insertPayment(
            String paymentTitle,
            int paymentLoanId,
            BigDecimal paymentAmount,
            String paymentMethod
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        PaymentRequest paymentRequest = new PaymentRequest();
        paymentRequest.setPaymentTitle(paymentTitle);
        paymentRequest.setPaymentLoanId(paymentLoanId);
        paymentRequest.setPaymentAmount(paymentAmount);
        paymentRequest.setPaymentMethod(paymentMethod);

        String json = objectMapper.writeValueAsString(paymentRequest);

        HttpRequest httpRequest = apiClient.createPostRequest("/api/payments", json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            PaymentResponse paymentResponse;

            try {
                paymentResponse = objectMapper.readValue(response.body(),PaymentResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return paymentResponse;
        });
    }

    public CompletableFuture<HttpResponse<String>> deletePayment(int paymentId) {

        HttpRequest httpRequest = apiClient.createDeleteRequest("/api/payments/" + paymentId);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            return response;
        });
    }

}
