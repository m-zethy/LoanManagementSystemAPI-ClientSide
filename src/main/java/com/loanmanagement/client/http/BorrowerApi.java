package com.loanmanagement.client.http;


// IMPORT PACKAGES =========================================================== //
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.loanmanagement.client.dto.BorrowerRequest;
import com.loanmanagement.client.dto.BorrowerResponse;


// IMPORT JAVA LIBRARY ======================================================= //
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.CompletableFuture;


// MAIN CLASS ================================================================ //
public class BorrowerApi{

    // MAIN VARIABLES ======================================================== //
    private final ApiClient apiClient;


    // CONSTRUCTOR =========================================================== //
    public BorrowerApi(ApiClient apiClient) {

        this.apiClient = apiClient;
    }


    // GETTERS METHOD ======================================================== //
    public CompletableFuture<HashMap<Integer, BorrowerResponse>> getAllBorrowers() {

        HttpRequest httpRequest = apiClient.createGetRequest("/api/borrowers");

        return apiClient.sendAsyncRequest(httpRequest)
                .thenApply(response -> {

                    ObjectMapper objectMapper = new ObjectMapper();
                    objectMapper.registerModule(new JavaTimeModule());
                    List<BorrowerResponse> borrowersRetrieved;

                    try {

                        borrowersRetrieved = objectMapper.readValue(
                                response.body(),
                                new TypeReference<List<BorrowerResponse>>() {}
                        );
                    } catch (JsonProcessingException e) {

                        throw new RuntimeException(e);
                    }

                    HashMap<Integer, BorrowerResponse> borrowerContainer = new HashMap<>();

                    for (BorrowerResponse borrower : borrowersRetrieved) {

                        borrowerContainer.put(borrower.getBorrowerId(), borrower);
                    }

                    return borrowerContainer;
                });
    }

    public CompletableFuture<BorrowerResponse> getBorrower(int borrowerId) {

        HttpRequest httpRequest = apiClient.createGetRequest("api/borrowers/" + borrowerId);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());

            try {

                return objectMapper.readValue(
                        response.body(),
                        BorrowerResponse.class
                );
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }
        });
    }


    // CREATE & DELETE METHOD ================================================ //
    public CompletableFuture<BorrowerResponse> insertBorrower(
            String borrowerName_temp,
            LocalDate borrowerBirthday_temp,
            char borrowerGender_temp,
            String borrowerAddress_temp,
            String borrowerPhoneNo_temp,
            String borrowerEmailAddress_temp
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        BorrowerRequest borrowerRequest = new BorrowerRequest();
        borrowerRequest.setBorrowerName(borrowerName_temp);
        borrowerRequest.setBorrowerBirthday(borrowerBirthday_temp);
        borrowerRequest.setBorrowerGender(borrowerGender_temp);
        borrowerRequest.setBorrowerAddress(borrowerAddress_temp);
        borrowerRequest.setBorrowerPhoneNo(borrowerPhoneNo_temp);
        borrowerRequest.setBorrowerEmailAddress(borrowerEmailAddress_temp);

        String json = objectMapper.writeValueAsString(borrowerRequest);

        HttpRequest httpRequest = apiClient.createPostRequest("/api/borrowers", json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            BorrowerResponse borrowerResponse;

            try {
                borrowerResponse = objectMapper.readValue(response.body(),BorrowerResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return borrowerResponse;
        });
    }

    public CompletableFuture<HttpResponse<String>> deleteBorrower(int borrowerID_temp) {

        HttpRequest httpRequest = apiClient.createDeleteRequest("/api/borrowers/" + borrowerID_temp);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            return response;
        });
    }


    // UPDATE METHODS ======================================================== //
    public CompletableFuture<BorrowerResponse> updateBorrower(
            int borrowerID_temp,
            String newBorrowerName,
            LocalDate newBorrowerBirthday,
            char newBorrowerGender,
            String newBorrowerAddress,
            String newBorrowerPhoneNo,
            String newBorrowerEmailAddress,
            String newBorrowerStatus
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        BorrowerRequest borrowerRequest = new BorrowerRequest();
        borrowerRequest.setBorrowerName(newBorrowerName);
        borrowerRequest.setBorrowerBirthday(newBorrowerBirthday);
        borrowerRequest.setBorrowerGender(newBorrowerGender);
        borrowerRequest.setBorrowerAddress(newBorrowerAddress);
        borrowerRequest.setBorrowerPhoneNo(newBorrowerPhoneNo);
        borrowerRequest.setBorrowerEmailAddress(newBorrowerEmailAddress);
        borrowerRequest.setBorrowerStatus(newBorrowerStatus);

        String json = objectMapper.writeValueAsString(borrowerRequest);

        HttpRequest httpRequest = apiClient.createPutRequest("/api/borrowers/" + borrowerID_temp, json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            BorrowerResponse borrowerResponse;

            try {
                borrowerResponse = objectMapper.readValue(response.body(),BorrowerResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return borrowerResponse;
        });
    }

    public CompletableFuture<BorrowerResponse> patchBorrower(
            int borrowerID_temp,
            String newBorrowerName,
            LocalDate newBorrowerBirthday,
            char newBorrowerGender,
            String newBorrowerAddress,
            String newBorrowerPhoneNo,
            String newBorrowerEmailAddress,
            String newBorrowerStatus
    ) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        BorrowerRequest borrowerRequest = new BorrowerRequest();
        borrowerRequest.setBorrowerName(newBorrowerName);
        borrowerRequest.setBorrowerBirthday(newBorrowerBirthday);
        borrowerRequest.setBorrowerGender(newBorrowerGender);
        borrowerRequest.setBorrowerAddress(newBorrowerAddress);
        borrowerRequest.setBorrowerPhoneNo(newBorrowerPhoneNo);
        borrowerRequest.setBorrowerEmailAddress(newBorrowerEmailAddress);
        borrowerRequest.setBorrowerStatus(newBorrowerStatus);

        String json = objectMapper.writeValueAsString(borrowerRequest);

        HttpRequest httpRequest = apiClient.createPutRequest("/api/borrowers/" + borrowerID_temp, json);

        return apiClient.sendAsyncRequest(httpRequest).thenApply(response -> {

            BorrowerResponse borrowerResponse;

            try {
                borrowerResponse = objectMapper.readValue(response.body(),BorrowerResponse.class);
            } catch (JsonProcessingException e) {

                throw new RuntimeException(e);
            }

            return borrowerResponse;
        });
    }

}
