package com.yourapp.weather.service;

import com.yourapp.weather.client.WeatherProviderClient;
import com.yourapp.weather.model.Region;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class WeatherIngestService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherIngestService.class);
    private final RegionService regionService;
    private final WeatherService weatherService;
    private final WeatherProviderClient providerClient;

    public WeatherIngestService(RegionService regionService, WeatherService weatherService, WeatherProviderClient providerClient) {
        this.regionService = regionService;
        this.weatherService = weatherService;
        this.providerClient = providerClient;
    }

    @Scheduled(cron = "0 10 2 * * *", zone = "UTC")
    public void ingestDailyWeather() {
        LocalDate date = LocalDate.now(ZoneOffset.UTC).minusDays(1);
        List<Region> regions = regionService.listRegions();
        logger.info("Daily ingest job triggered for {} regions on {}", regions.size(), date);

        for (Region region : regions) {
            try {
                var providerWeather = providerClient.fetchDailyWeather(region, date);
                weatherService.upsertFromProvider(region.getId(), providerWeather);
            } catch (Exception ex) {
                logger.warn("Failed to ingest weather for region {} on {}", region.getId(), date, ex);
            }
        }
    }
}
