package com.yourapp.weather.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public class RegionResponse {
    private UUID id;
    private String name;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private OffsetDateTime createdAt;

    public RegionResponse(UUID id, String name, BigDecimal latitude, BigDecimal longitude, OffsetDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
