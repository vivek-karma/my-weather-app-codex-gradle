package com.yourapp.weather.service;

import com.yourapp.weather.dto.RegionRequest;
import com.yourapp.weather.model.Region;
import com.yourapp.weather.repository.RegionRepository;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class RegionService {
    private final RegionRepository regionRepository;

    public RegionService(RegionRepository regionRepository) {
        this.regionRepository = regionRepository;
    }

    public Region createRegion(RegionRequest request) {
        Region region = new Region(
                UUID.randomUUID(),
                request.getName(),
                request.getLatitude(),
                request.getLongitude(),
                OffsetDateTime.now(ZoneOffset.UTC)
        );
        return regionRepository.save(region);
    }

    public List<Region> listRegions() {
        return regionRepository.findAll();
    }
}
