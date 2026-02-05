package com.yourapp.weather.controller;

import com.yourapp.weather.dto.RegionRequest;
import com.yourapp.weather.dto.RegionResponse;
import com.yourapp.weather.mapper.RegionMapper;
import com.yourapp.weather.model.Region;
import com.yourapp.weather.service.RegionService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/regions")
public class RegionController {
    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @GetMapping
    public List<RegionResponse> listRegions() {
        List<Region> regions = regionService.listRegions();
        return regions.stream().map(RegionMapper::toResponse).collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegionResponse createRegion(@Valid @RequestBody RegionRequest request) {
        Region region = regionService.createRegion(request);
        return RegionMapper.toResponse(region);
    }
}
