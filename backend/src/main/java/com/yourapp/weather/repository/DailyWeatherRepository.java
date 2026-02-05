package com.yourapp.weather.repository;

import com.yourapp.weather.model.DailyWeather;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyWeatherRepository extends JpaRepository<DailyWeather, UUID> {
    Optional<DailyWeather> findByRegionIdAndDate(UUID regionId, LocalDate date);
    List<DailyWeather> findByRegionIdOrderByDateDesc(UUID regionId);
    boolean existsByRegionIdAndDate(UUID regionId, LocalDate date);
}
