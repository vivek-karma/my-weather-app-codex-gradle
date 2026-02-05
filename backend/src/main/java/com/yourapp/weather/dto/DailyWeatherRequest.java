package com.yourapp.weather.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class DailyWeatherRequest {
    @NotNull
    private UUID regionId;

    @NotNull
    private LocalDate date;

    private BigDecimal tempMin;
    private BigDecimal tempMax;
    private BigDecimal tempAvg;
    private BigDecimal humidity;
    private BigDecimal windSpeed;
    private BigDecimal precipitation;
    private String weatherSummary;

    @NotBlank
    private String source;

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

    public void setRegionId(UUID regionId) {
        this.regionId = regionId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTempMin(BigDecimal tempMin) {
        this.tempMin = tempMin;
    }

    public void setTempMax(BigDecimal tempMax) {
        this.tempMax = tempMax;
    }

    public void setTempAvg(BigDecimal tempAvg) {
        this.tempAvg = tempAvg;
    }

    public void setHumidity(BigDecimal humidity) {
        this.humidity = humidity;
    }

    public void setWindSpeed(BigDecimal windSpeed) {
        this.windSpeed = windSpeed;
    }

    public void setPrecipitation(BigDecimal precipitation) {
        this.precipitation = precipitation;
    }

    public void setWeatherSummary(String weatherSummary) {
        this.weatherSummary = weatherSummary;
    }

    public void setSource(String source) {
        this.source = source;
    }
}
