package com.yourapp.weather.mapper;

import com.yourapp.weather.dto.RegionResponse;
import com.yourapp.weather.model.Region;

public class RegionMapper {
    private RegionMapper() {
    }

    public static RegionResponse toResponse(Region region) {
        return new RegionResponse(
                region.getId(),
                region.getName(),
                region.getLatitude(),
                region.getLongitude(),
                region.getCreatedAt()
        );
    }
}
