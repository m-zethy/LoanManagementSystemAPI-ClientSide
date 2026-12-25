package com.loanmanagement.client.http;


// IMPORT PACKAGES =========================================================== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.loanmanagement.client.dto.LoanRequest;
import com.loanmanagement.client.dto.LoanResponse;


// IMPORT JAVA LIBRARY ======================================================= //
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ================================================================ //
public class LoanApi {


    // MAIN VARIABLES ======================================================== //
    private final ApiClient apiClient;


    // CONSTRUCTOR =========================================================== //
    public LoanApi(ApiClient apiClient) {

        this.apiClient = apiClient;
    }


    // GETTER METHODS ======================================================== //
    public CompletableFuture<HashMap<Integer, LoanResponse>> getAllLoans() {

        HttpRequest httpRequest = apiClient.createGetRequest("/api/loans");

        return apiClient.sendAsyncRequest(httpRequest)
                .thenApply(response -> {

                    ObjectMapper objectMapper = new ObjectMapper();
                    objectMapper.registerModule(new JavaTimeModule());
                    List<LoanResponse> loansRetrieved;

                    try {

                        loansRetrieved = objectMapper.readValue(
                                response.body(),
                                new TypeReference<List<LoanResponse>>() {}
                        );
                    } catch (JsonProcessingException e) {

                        throw new RuntimeException(e);
                    }

                    HashMap<Integer, LoanResponse> loanContainer = new HashMap<>();

                    for (LoanResponse loan : loansRetrieved) {

                        loanContainer.put(loan.getLoanId(), loan);
                    }

                    return loanContainer;
                });
    }

    public CompletableFuture<LoanResponse> getLoan(int loanId) {

        HttpRequest httpRequest = apiClient.createGetRequest("api/loans/" + loanId);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());

            try {

                return objectMapper.readValue(
                        response.body(),
                        LoanResponse.class
                );
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }
        });
    }


    // CREATE & DELETE METHODS =============================================== //
    public CompletableFuture<LoanResponse> insertLoan(
            int loanBorrowerId,
            BigDecimal loanPrincipalAmount,
            String loanInterestType,
            BigDecimal loanInterestRate,
            BigDecimal loanNumberInYears
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        LoanRequest loanRequest = new LoanRequest();
        loanRequest.setLoanBorrowerId(loanBorrowerId);
        loanRequest.setLoanPrincipalAmount(loanPrincipalAmount);
        loanRequest.setLoanInterestRate(loanInterestRate);
        loanRequest.setLoanInterestType(loanInterestType);
        loanRequest.setLoanNumberInYears(loanNumberInYears);

        String json = objectMapper.writeValueAsString(loanRequest);

        System.out.println(json);

        HttpRequest httpRequest = apiClient.createPostRequest("/api/loans", json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            LoanResponse loanResponse;

            try {
                loanResponse = objectMapper.readValue(response.body(),LoanResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return loanResponse;
        });
    }

    public CompletableFuture<HttpResponse<String>> deleteLoan(int loanId) {

        HttpRequest httpRequest = apiClient.createDeleteRequest("/api/loans/" + loanId);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            return response;
        });
    }


    // UPDATE METHODS ======================================================== //
    public CompletableFuture<LoanResponse> updateLoan(
            int loanId,
            int newLoanBorrowerId,
            BigDecimal newLoanPrincipalAmount,
            String newLoanInterestType,
            BigDecimal newLoanInterestRate,
            BigDecimal newLoanNumberInYears,
            String newLoanStatus
    ) throws JsonProcessingException  {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        LoanRequest loanRequest = new LoanRequest();
        loanRequest.setLoanBorrowerId(newLoanBorrowerId);
        loanRequest.setLoanPrincipalAmount(newLoanPrincipalAmount);
        loanRequest.setLoanInterestRate(newLoanInterestRate);
        loanRequest.setLoanInterestType(newLoanInterestType);
        loanRequest.setLoanNumberInYears(newLoanNumberInYears);
        loanRequest.setLoanStatus(newLoanStatus);

        String json = objectMapper.writeValueAsString(loanRequest);

        HttpRequest httpRequest = apiClient.createPutRequest("/api/loans/" + loanId, json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            LoanResponse loanResponse;

            try {
                loanResponse = objectMapper.readValue(response.body(),LoanResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return loanResponse;
        });
    }

    public CompletableFuture<LoanResponse> patchLoan(
            int loanId,
            int newLoanBorrowerId,
            BigDecimal newLoanPrincipalAmount,
            String newLoanInterestType,
            BigDecimal newLoanInterestRate,
            BigDecimal newLoanNumberInYears,
            String newLoanStatus
    ) throws JsonProcessingException  {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        LoanRequest loanRequest = new LoanRequest();
        loanRequest.setLoanBorrowerId(newLoanBorrowerId);
        loanRequest.setLoanPrincipalAmount(newLoanPrincipalAmount);
        loanRequest.setLoanInterestRate(newLoanInterestRate);
        loanRequest.setLoanInterestType(newLoanInterestType);
        loanRequest.setLoanNumberInYears(newLoanNumberInYears);
        loanRequest.setLoanStatus(newLoanStatus);

        String json = objectMapper.writeValueAsString(loanRequest);

        HttpRequest httpRequest = apiClient.createPutRequest("/api/loans/" + loanId, json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            LoanResponse loanResponse;

            try {
                loanResponse = objectMapper.readValue(response.body(),LoanResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return loanResponse;
        });
    }

}
