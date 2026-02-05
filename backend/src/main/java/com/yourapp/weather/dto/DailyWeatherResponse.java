package com.yourapp.weather.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class DailyWeatherResponse {
    private UUID id;
    private UUID regionId;
    private LocalDate date;
    private BigDecimal tempMin;
    private BigDecimal tempMax;
    private BigDecimal tempAvg;
    private BigDecimal humidity;
    private BigDecimal windSpeed;
    private BigDecimal precipitation;
    private String weatherSummary;
    private String source;
    private OffsetDateTime createdAt;

    public DailyWeatherResponse(
            UUID id,
            UUID regionId,
            LocalDate date,
            BigDecimal tempMin,
            BigDecimal tempMax,
            BigDecimal tempAvg,
            BigDecimal humidity,
            BigDecimal windSpeed,
            BigDecimal precipitation,
            String weatherSummary,
            String source,
            OffsetDateTime createdAt
    ) {
        this.id = id;
        this.regionId = regionId;
        this.date = date;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        this.tempAvg = tempAvg;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
        this.weatherSummary = weatherSummary;
        this.source = source;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getRegionId() {
        return regionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getTempMin() {
        return tempMin;
    }

    public BigDecimal getTempMax() {
        return tempMax;
    }

    public BigDecimal getTempAvg() {
        return tempAvg;
    }

    public BigDecimal getHumidity() {
        return humidity;
    }

    public BigDecimal getWindSpeed() {
        return windSpeed;
    }

    public BigDecimal getPrecipitation() {
        return precipitation;
    }

    public String getWeatherSummary() {
        return weatherSummary;
    }

    public String getSource() {
        return source;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
