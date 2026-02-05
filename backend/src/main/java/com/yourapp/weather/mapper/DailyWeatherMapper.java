package com.yourapp.weather.mapper;

import com.yourapp.weather.dto.DailyWeatherResponse;
import com.yourapp.weather.model.DailyWeather;

public class DailyWeatherMapper {
    private DailyWeatherMapper() {
    }

    public static DailyWeatherResponse toResponse(DailyWeather weather) {
        return new DailyWeatherResponse(
                weather.getId(),
                weather.getRegionId(),
                weather.getDate(),
                weather.getTempMin(),
                weather.getTempMax(),
                weather.getTempAvg(),
                weather.getHumidity(),
                weather.getWindSpeed(),
                weather.getPrecipitation(),
                weather.getWeatherSummary(),
                weather.getSource(),
                weather.getCreatedAt()
        );
    }
}
