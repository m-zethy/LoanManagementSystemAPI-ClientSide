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

    public HttpRequest createPostRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpRequest createPutRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpRequest createPatchRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(json))
                .method("PATCH", HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpResponse<String> sendRequest(HttpRequest httpRequest) throws IOException, InterruptedException {

        return httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }

}
