package com.yourapp.weather.controller;

import com.yourapp.weather.dto.DailyWeatherRequest;
import com.yourapp.weather.dto.DailyWeatherResponse;
import com.yourapp.weather.mapper.DailyWeatherMapper;
import com.yourapp.weather.model.DailyWeather;
import com.yourapp.weather.service.WeatherService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public List<DailyWeatherResponse> getWeather(
            @RequestParam UUID regionId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        if (date != null) {
            DailyWeather weather = weatherService.getByRegionAndDate(regionId, date);
            return List.of(DailyWeatherMapper.toResponse(weather));
        }

        return weatherService.listByRegion(regionId)
                .stream()
                .map(DailyWeatherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DailyWeatherResponse createWeather(@Valid @RequestBody DailyWeatherRequest request) {
        DailyWeather weather = weatherService.createDailyWeather(request);
        return DailyWeatherMapper.toResponse(weather);
    }
}
