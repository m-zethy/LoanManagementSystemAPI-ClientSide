package com.loanmanagement.client;

import com.loanmanagement.client.dto.BorrowerRequest;
import com.loanmanagement.client.http.ApiClient;

import java.time.LocalDate;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.loanmanagement.client.dto.BorrowerResponse;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        BorrowerRequest borrower = new BorrowerRequest();


        String json = objectMapper.writeValueAsString(borrower);

        ApiClient apiClient = new ApiClient();

        HttpRequest httpRequest = apiClient.createPostRequest("http://localhost:8080/api/borrowers", json);
        HttpResponse<String> httpResponse = apiClient.sendRequest(httpRequest);

        BorrowerResponse insertedBorrower = objectMapper.readValue(httpResponse.body(), BorrowerResponse.class);

        System.out.println("Status: " + httpResponse.statusCode());
        System.out.println("Object Details:");
        System.out.println("ID: " + insertedBorrower.getBorrowerId());
        System.out.println("Name: " + insertedBorrower.getBorrowerId());
        System.out.println("Birthday: " + insertedBorrower.getBorrowerId());
        System.out.println("Gender: " + insertedBorrower.getBorrowerId());
        System.out.println("Address: " + insertedBorrower.getBorrowerId());
        System.out.println("Phone No: " + insertedBorrower.getBorrowerId());
        System.out.println("Email: " + insertedBorrower.getBorrowerId());
        System.out.println("Status: " + insertedBorrower.getBorrowerId());
        System.out.println("Date Created: " + insertedBorrower.getBorrowerId());
        System.out.println("latest Update: " + insertedBorrower.getBorrowerId());

    }

}
