package com.loanmanagement.client.http;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class ApiClient {

    private final HttpClient httpClient;

    private final String baseUrl = "http://localhost:8080";

    public ApiClient() {

        this.httpClient = HttpClient.newHttpClient();
    }

    public HttpRequest createGetRequest(String endpoint) {

        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .GET()
                .header("Accept", "application/json")
                .build();
    }

    public HttpRequest createPostRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpRequest createPutRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpRequest createPatchRequest(String endpoint, String json) {

        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .method("PATCH", HttpRequest.BodyPublishers.ofString(json))
                .headers("Accept", "application/json", "Content-Type", "application/json")
                .build();
    }

    public HttpRequest createDeleteRequest(String endpoint) {

        return HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + endpoint))
                .DELETE()
                .header("Accept", "application/json")
                .build();
    }

    public HttpResponse<String> sendRequest(HttpRequest httpRequest) throws IOException, InterruptedException {

        return httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }

    public CompletableFuture<HttpResponse<String>> sendAsyncRequest(HttpRequest httpRequest) {

        return httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString());
    }

}
