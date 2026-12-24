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

    public CompletableFuture<Void> deleteLoan(int loanId) {

        HttpRequest httpRequest = apiClient.createDeleteRequest("/api/loans/" + loanId);

        return apiClient.sendAsyncRequest(httpRequest).thenAccept(response -> {

            System.out.println("Status: " + response.statusCode());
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


    // VALIDATOR (HELPER) METHODS ============================================ //
    private void loanAccountBorrowerIDValidator(int loanAccountBorrowerID_temp) {

        if (loanAccountBorrowerID_temp < 100001 && loanAccountBorrowerID_temp > 199999) {

            throw new IllegalArgumentException("Invalid borrower id.");
        }
        /*
        if (!borrowerManagement.getAllBorrowerID().contains(loanAccountBorrowerID_temp)) {

            throw new IllegalArgumentException("Borrower ID does not exists.");
        }

         */
    }

    private void loanAccountPrincipalAmountValidator(BigDecimal loanAccountPrincipalAmount_temp) {

        if (loanAccountPrincipalAmount_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Amount inputted must be greater than zero.");
        }
    }

    private void loanAccountInterestTypeValidator(String loanAccountInterestType_temp) {

        if (loanAccountInterestType_temp == null || loanAccountInterestType_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!loanAccountInterestType_temp.toLowerCase().contains("simple") && !loanAccountInterestType_temp.toLowerCase().contains("compound")) {

            throw new IllegalArgumentException("Chosen interest type is invalid.");
        }
    }

    private void loanAccountInterestRateValidator(BigDecimal loanAccountInterestRate_temp) {

        if (loanAccountInterestRate_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Interest rate must be greater than zero.");
        }
    }

    private void loanAccountTimeNumberValidator(BigDecimal loanAccountInterestRate_temp) {

        if (loanAccountInterestRate_temp.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Number of time must be greater than zero.");
        }
    }

    private void loanAccountTimeTypeValidator(String loanAccountTimeType_temp) {

        if (loanAccountTimeType_temp == null || loanAccountTimeType_temp.isBlank()) {

            throw new IllegalArgumentException("Interest type cannot be blank.");
        }

        if (!loanAccountTimeType_temp.toLowerCase().contains("year") &&
                !loanAccountTimeType_temp.toLowerCase().contains("month") &&
                !loanAccountTimeType_temp.toLowerCase().contains("week")
        ) {

            throw new IllegalArgumentException("Chosen time unit is invalid.");
        }
    }

    private void loanAccountStatusValidator(String loanAccountStatus_temp) {

        if (!java.util.Set.of(
                "ACTIVE",
                "INACTIVE",
                "FULLY PAID"
        ).contains(loanAccountStatus_temp)) {

            throw new IllegalArgumentException("Invalid loan account status.");
        }
    }

    /*
    BigDecimal loanAccountInterestRate_temp = loanAccountInterestRate_temp_parameter.divide(new BigDecimal("100"));

        loanAccountBorrowerIDValidator(loanAccountBorrowerID_temp);
        loanAccountPrincipalAmountValidator(loanAccountPrincipalAmount_temp);
        loanAccountInterestTypeValidator(loanAccountInterestType_temp_parameter);
        loanAccountInterestRateValidator(loanAccountInterestRate_temp);
        loanAccountTimeNumberValidator(loanAccountTimeNumber_temp);
        loanAccountTimeTypeValidator(loanAccountTimeType_temp);

        BigDecimal loanAccountNumberInYears_temp = null;
        if (loanAccountTimeType_temp.toLowerCase().trim().contains("week")) {

            loanAccountNumberInYears_temp = (loanAccountTimeNumber_temp.multiply(
                    new BigDecimal("365").divide(new BigDecimal("52"))
            )).divide(new BigDecimal("365"));
        } else if (loanAccountTimeType_temp.toLowerCase().trim().contains("month")) {

            loanAccountNumberInYears_temp = (loanAccountTimeNumber_temp.multiply(
                    new BigDecimal("365").divide(new BigDecimal("12"))
            )).divide(new BigDecimal("365"));
        } else if (loanAccountTimeType_temp.toLowerCase().trim().contains("year")) {

            loanAccountNumberInYears_temp = loanAccountTimeNumber_temp;
        } else throw new IllegalArgumentException("Invalid time unit.");

        String loanAccountInterestType_temp;
        if (loanAccountInterestType_temp_parameter.toLowerCase().contains("simple")) {

            loanAccountInterestType_temp = "SIMPLE";
        } else if (loanAccountInterestType_temp_parameter.toLowerCase().contains("compound")) {

            loanAccountInterestType_temp = "COMPOUND";
        } else throw new IllegalArgumentException("Interest type is not under option.");
     */

}
