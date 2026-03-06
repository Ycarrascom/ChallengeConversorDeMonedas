package com.alura.conversordemoneda.app;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateClient {

    private static final String API_KEY = " https://v6.exchangerate-api.com/v6/231fb486ae7254ec8706c1c5/latest/USD";
    private static final String BASE_URL =
            "https://v6.exchangerate-api.com/v6/";

    public String getPairConversion(String from, String to, double amount)
            throws Exception {

        String url = BASE_URL + API_KEY + "/pair/" + from + "/" + to + "/" + amount;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}