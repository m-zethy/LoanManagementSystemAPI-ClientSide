package com.loanmanagement.client;

import com.loanmanagement.client.dto.BorrowerRequest;
import com.loanmanagement.client.http.ApiClient;

import java.time.LocalDate;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.loanmanagement.client.dto.BorrowerResponse;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        /*
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        BorrowerRequest borrower = new BorrowerRequest();
        borrower.setBorrowerName("Marqui Buag");
        borrower.setBorrowerBirthday(LocalDate.parse("2007-04-03"));
        borrower.setBorrowerGender('F');
        borrower.setBorrowerAddress("Luzon");
        borrower.setBorrowerPhoneNo("09546372819");
        borrower.setBorrowerEmailAddress("marqui@exampl.com");

        String json = objectMapper.writeValueAsString(borrower);

        ApiClient apiClient = new ApiClient();

        HttpRequest httpRequest = apiClient.createPutRequest("http://localhost:8080/api/borrowers/1100001", json);
        HttpResponse<String> httpResponse = apiClient.sendRequest(httpRequest);

        BorrowerResponse insertedBorrower = objectMapper.readValue(httpResponse.body(), BorrowerResponse.class);

        System.out.println("Status: " + httpResponse.statusCode());
        System.out.println("Object Details:");
        System.out.println("ID: " + insertedBorrower.getBorrowerId());
        System.out.println("Name: " + insertedBorrower.getBorrowerName());
        System.out.println("Birthday: " + insertedBorrower.getBorrowerBirthday());
        System.out.println("Gender: " + insertedBorrower.getBorrowerGender());
        System.out.println("Address: " + insertedBorrower.getBorrowerAddress());
        System.out.println("Phone No: " + insertedBorrower.getBorrowerPhoneNo());
        System.out.println("Email: " + insertedBorrower.getBorrowerEmailAddress());
        System.out.println("Status: " + insertedBorrower.getBorrowerStatus());
        System.out.println("Date Created: " + insertedBorrower.getBorrowerDateOfCreation());
        System.out.println("latest Update: " + insertedBorrower.getBorrowerLatestUpdate());
        */

        ApiClient apiClient = new ApiClient();

        HttpRequest httpRequest = apiClient.createGetRequest("/api/borrowers/1100001");

        CompletableFuture<Void> future =
                apiClient.sendAsyncRequest(httpRequest).thenAccept(response -> {
            System.out.println("Status: " + response.statusCode());
            System.out.println("Body: " + response.body());

        }).exceptionally(exception -> {
            System.out.println("Request failed!");
            exception.printStackTrace();
            return null;
        });

        future.join();
    }

}
