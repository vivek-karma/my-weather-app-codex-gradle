package com.yourapp.weather.client;

import com.yourapp.weather.model.Region;
import java.time.LocalDate;

public interface WeatherProviderClient {
    ProviderDailyWeather fetchDailyWeather(Region region, LocalDate date);
}
