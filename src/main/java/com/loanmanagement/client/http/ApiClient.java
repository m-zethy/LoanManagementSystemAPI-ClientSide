package com.loanmanagement.client.http;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    private final HttpClient httpClient;

    public ApiClient() {

        this.httpClient = HttpClient.newHttpClient();
    }

    public HttpRequest createGetRequest(String endpoint) {

        return HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .GET()
                .header("Accept", "application/json")
                .build();
    }

    public HttpResponse<String> sendRequest(HttpRequest httpRequest) throws IOException, InterruptedException {

        return httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }

}
