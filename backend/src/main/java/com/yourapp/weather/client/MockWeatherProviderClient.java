package com.yourapp.weather.client;

import com.yourapp.weather.model.Region;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Random;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.weather.provider", havingValue = "mock")
public class MockWeatherProviderClient implements WeatherProviderClient {
    @Override
    public ProviderDailyWeather fetchDailyWeather(Region region, LocalDate date) {
        Random random = new Random(seed(region.getId().toString(), date));
        BigDecimal base = BigDecimal.valueOf(15 + random.nextInt(15));
        BigDecimal spread = BigDecimal.valueOf(4 + random.nextInt(6));
        BigDecimal tempMin = base.subtract(spread);
        BigDecimal tempMax = base.add(spread);
        BigDecimal tempAvg = tempMin.add(tempMax).divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);

        BigDecimal humidity = BigDecimal.valueOf(40 + random.nextInt(50));
        BigDecimal wind = BigDecimal.valueOf(3 + random.nextInt(15));
        BigDecimal precipitation = BigDecimal.valueOf(random.nextInt(10)).setScale(2, RoundingMode.HALF_UP);
        String summary = precipitation.compareTo(BigDecimal.valueOf(1)) > 0 ? "Rain" : "Clear";

        return new ProviderDailyWeather(
                date,
                tempMin.setScale(2, RoundingMode.HALF_UP),
                tempMax.setScale(2, RoundingMode.HALF_UP),
                tempAvg,
                humidity.setScale(2, RoundingMode.HALF_UP),
                wind.setScale(2, RoundingMode.HALF_UP),
                precipitation,
                summary,
                "mock"
        );
    }

    private long seed(String regionId, LocalDate date) {
        return (regionId + date).hashCode();
    }
}
