package com.yourapp.weather.client;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProviderDailyWeather {
    private final LocalDate date;
    private final BigDecimal tempMin;
    private final BigDecimal tempMax;
    private final BigDecimal tempAvg;
    private final BigDecimal humidity;
    private final BigDecimal windSpeed;
    private final BigDecimal precipitation;
    private final String summary;
    private final String source;

    public ProviderDailyWeather(
            LocalDate date,
            BigDecimal tempMin,
            BigDecimal tempMax,
            BigDecimal tempAvg,
            BigDecimal humidity,
            BigDecimal windSpeed,
            BigDecimal precipitation,
            String summary,
            String source
    ) {
        this.date = date;
        this.tempMin = tempMin;
        this.tempMax = tempMax;
        this.tempAvg = tempAvg;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.precipitation = precipitation;
        this.summary = summary;
        this.source = source;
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

    public String getSummary() {
        return summary;
    }

    public String getSource() {
        return source;
    }
}
