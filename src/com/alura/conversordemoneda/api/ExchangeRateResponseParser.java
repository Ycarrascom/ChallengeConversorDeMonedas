package com.alura.conversordemoneda.app;

public class ExchangeRateResponseParser {

    public Map<String, Double> parseRates(String json) {

        Gson gson = new Gson();

        ExchangeResponse response =
                gson.fromJson(json, ExchangeResponse.class);

        return response.conversion_rates;
    }
}
