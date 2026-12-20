package com.loanmanagement.client;

import com.loanmanagement.client.http.ApiClient;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        ApiClient apiClient = new ApiClient();

        HttpRequest httpRequest = apiClient.createGetRequest(
                "http://localhost:8080/api/borrowers"
        );

        HttpResponse<String> httpResponse = apiClient.sendRequest(httpRequest);

        System.out.println("Status: " + httpResponse.statusCode());
        System.out.println("Response Body:");
        System.out.println(httpResponse.body());
    }

}
