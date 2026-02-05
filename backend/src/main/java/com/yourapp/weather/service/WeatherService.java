package com.yourapp.weather.service;

import com.yourapp.weather.client.ProviderDailyWeather;
import com.yourapp.weather.dto.DailyWeatherRequest;
import com.yourapp.weather.model.DailyWeather;
import com.yourapp.weather.repository.DailyWeatherRepository;
import com.yourapp.weather.repository.RegionRepository;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class WeatherService {
    private final DailyWeatherRepository dailyWeatherRepository;
    private final RegionRepository regionRepository;

    public WeatherService(DailyWeatherRepository dailyWeatherRepository, RegionRepository regionRepository) {
        this.dailyWeatherRepository = dailyWeatherRepository;
        this.regionRepository = regionRepository;
    }

    public DailyWeather createDailyWeather(DailyWeatherRequest request) {
        if (!regionRepository.existsById(request.getRegionId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Region not found");
        }

        DailyWeather weather = new DailyWeather(
                UUID.randomUUID(),
                request.getRegionId(),
                request.getDate(),
                request.getTempMin(),
                request.getTempMax(),
                request.getTempAvg(),
                request.getHumidity(),
                request.getWindSpeed(),
                request.getPrecipitation(),
                request.getWeatherSummary(),
                request.getSource(),
                OffsetDateTime.now(ZoneOffset.UTC)
        );

        return dailyWeatherRepository.save(weather);
    }

    public DailyWeather upsertFromProvider(UUID regionId, ProviderDailyWeather providerWeather) {
        if (!regionRepository.existsById(regionId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Region not found");
        }

        Optional<DailyWeather> existing = dailyWeatherRepository.findByRegionIdAndDate(regionId, providerWeather.getDate());
        if (existing.isPresent()) {
            DailyWeather weather = existing.get();
            weather.setTempMin(providerWeather.getTempMin());
            weather.setTempMax(providerWeather.getTempMax());
            weather.setTempAvg(providerWeather.getTempAvg());
            weather.setHumidity(providerWeather.getHumidity());
            weather.setWindSpeed(providerWeather.getWindSpeed());
            weather.setPrecipitation(providerWeather.getPrecipitation());
            weather.setWeatherSummary(providerWeather.getSummary());
            weather.setSource(providerWeather.getSource());
            return dailyWeatherRepository.save(weather);
        }

        DailyWeather weather = new DailyWeather(
                UUID.randomUUID(),
                regionId,
                providerWeather.getDate(),
                providerWeather.getTempMin(),
                providerWeather.getTempMax(),
                providerWeather.getTempAvg(),
                providerWeather.getHumidity(),
                providerWeather.getWindSpeed(),
                providerWeather.getPrecipitation(),
                providerWeather.getSummary(),
                providerWeather.getSource(),
                OffsetDateTime.now(ZoneOffset.UTC)
        );

        return dailyWeatherRepository.save(weather);
    }

    public List<DailyWeather> listByRegion(UUID regionId) {
        return dailyWeatherRepository.findByRegionIdOrderByDateDesc(regionId);
    }

    public DailyWeather getByRegionAndDate(UUID regionId, java.time.LocalDate date) {
        return dailyWeatherRepository.findByRegionIdAndDate(regionId, date)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Weather not found"));
    }
}
