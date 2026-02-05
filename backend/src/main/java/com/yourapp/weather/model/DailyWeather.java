package com.yourapp.weather.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "daily_weather",
    indexes = {
        @Index(name = "idx_daily_weather_region_date", columnList = "region_id, weather_date", unique = true)
    }
)
public class DailyWeather {
    @Id
    private UUID id;

    @Column(name = "region_id", nullable = false)
    private UUID regionId;

    @Column(name = "weather_date", nullable = false)
    private LocalDate date;

    @Column(name = "temp_min", precision = 5, scale = 2)
    private BigDecimal tempMin;

    @Column(name = "temp_max", precision = 5, scale = 2)
    private BigDecimal tempMax;

    @Column(name = "temp_avg", precision = 5, scale = 2)
    private BigDecimal tempAvg;

    @Column(precision = 5, scale = 2)
    private BigDecimal humidity;

    @Column(name = "wind_speed", precision = 6, scale = 2)
    private BigDecimal windSpeed;

    @Column(precision = 6, scale = 2)
    private BigDecimal precipitation;

    @Column(name = "weather_summary")
    private String weatherSummary;

    @Column(nullable = false)
    private String source;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    protected DailyWeather() {
    }

    public DailyWeather(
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

    public void setId(UUID id) {
        this.id = id;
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

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
