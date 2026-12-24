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
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;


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

    public CompletableFuture<Void> deleteBorrower(int borrowerID_temp) throws SQLException {

        HttpRequest httpRequest = apiClient.createDeleteRequest("/api/borrowers/" + borrowerID_temp);

        return apiClient.sendAsyncRequest(httpRequest).thenAccept(response -> {

            System.out.println("Status: " + response.statusCode());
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


    // VALIDATORS METHOD ===================================================== //
    private void borrowerNameValidator(String borrowerName_temp) {

        if (borrowerName_temp == null || borrowerName_temp.isBlank()) {

            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
    }

    private void borrowerBirthdayValidator(LocalDate borrowerBirthday_temp) {

        if (ChronoUnit.YEARS.between(borrowerBirthday_temp, LocalDate.now()) < 18) {

            throw new IllegalArgumentException("Borrower under 18 cannot create their own account.");
        }
    }

    private void borrowerGenderValidator(char borrowerGender_temp) {

        if (borrowerGender_temp != 'M' && borrowerGender_temp != 'm' &&
                borrowerGender_temp != 'F' && borrowerGender_temp != 'f' &&
                borrowerGender_temp != ' ' && borrowerGender_temp != '\0'
        ) {

            throw  new IllegalArgumentException("Invalid borrower gender input.");
        }
    }

    private void borrowerPhoneNoValidator(String borrowerPhoneNo_temp) {

        if (borrowerPhoneNo_temp == null || borrowerPhoneNo_temp.isBlank()) {

            throw new IllegalArgumentException("Borrower phone number cannot be empty.");
        }

        if (!borrowerPhoneNo_temp.trim().matches("[0-9+()\\-\\s]+")) {

            throw new IllegalArgumentException("Phone number contains invalid characters.");
        }

        String digitsOnly = borrowerPhoneNo_temp.trim().replaceAll("\\D", "");

        if (digitsOnly.length() < 7 || digitsOnly.length() > 15) {

            throw new IllegalArgumentException("Phone number must contain 7 to 15 digits.");
        }
    }

    private void borrowerEmaiAddressValidator(String borrowerEmailAddress_temp) {

        if (!borrowerEmailAddress_temp.isBlank()) {

            if (!borrowerEmailAddress_temp.trim().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                throw new IllegalArgumentException("Please enter a valid email address.");
            }
        }
    }

    private void borrowerStatusValidator(String borrowerStatus_temp) {

        if (!java.util.Set.of(
                "ACTIVE",
                "INACTIVE"
        ).contains(borrowerStatus_temp)) {

            throw new IllegalArgumentException("Invalid borrower status.");
        }
    }

}
