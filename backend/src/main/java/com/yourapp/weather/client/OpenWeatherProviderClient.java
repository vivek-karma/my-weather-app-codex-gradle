package com.yourapp.weather.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.yourapp.weather.model.Region;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
@ConditionalOnProperty(name = "app.weather.provider", havingValue = "openweather", matchIfMissing = true)
public class OpenWeatherProviderClient implements WeatherProviderClient {
    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String apiKey;
    private final String units;

    public OpenWeatherProviderClient(
            RestTemplateBuilder restTemplateBuilder,
            @Value("${app.weather.openweather.base-url}") String baseUrl,
            @Value("${app.weather.openweather.api-key}") String apiKey,
            @Value("${app.weather.units:metric}") String units
    ) {
        this.restTemplate = restTemplateBuilder.build();
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.units = units;
    }

    @Override
    public ProviderDailyWeather fetchDailyWeather(Region region, LocalDate date) {
        URI uri = UriComponentsBuilder.fromHttpUrl(baseUrl)
                .path("/data/3.0/onecall/day_summary")
                .queryParam("lat", region.getLatitude())
                .queryParam("lon", region.getLongitude())
                .queryParam("date", date)
                .queryParam("units", units)
                .queryParam("appid", apiKey)
                .build()
                .toUri();

        JsonNode response = restTemplate.getForObject(uri, JsonNode.class);
        if (response == null) {
            throw new IllegalStateException("OpenWeather response was empty");
        }

        BigDecimal tempMin = getDecimal(response.path("temperature"), "min");
        BigDecimal tempMax = getDecimal(response.path("temperature"), "max");
        BigDecimal tempAvg = average(tempMin, tempMax);
        BigDecimal humidity = getDecimal(response.path("humidity"), "afternoon");
        BigDecimal windSpeed = getDecimal(response.path("wind").path("max"), "speed");
        BigDecimal precipitation = getDecimal(response.path("precipitation"), "total");

        String summary = precipitation != null && precipitation.compareTo(BigDecimal.ZERO) > 0
                ? "Precipitation"
                : "Clear";

        return new ProviderDailyWeather(
                date,
                tempMin,
                tempMax,
                tempAvg,
                humidity,
                windSpeed,
                precipitation,
                summary,
                "openweather"
        );
    }

    private BigDecimal getDecimal(JsonNode node, String field) {
        JsonNode value = node.path(field);
        if (value.isMissingNode() || value.isNull()) {
            return null;
        }
        try {
            return new BigDecimal(value.asText()).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private BigDecimal average(BigDecimal min, BigDecimal max) {
        if (min == null || max == null) {
            return null;
        }
        return min.add(max).divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);
    }
}
