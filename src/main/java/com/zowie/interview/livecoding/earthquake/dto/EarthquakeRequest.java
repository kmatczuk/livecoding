package com.zowie.interview.livecoding.earthquake.dto;

import lombok.Builder;

import java.io.Serializable;
import java.math.BigDecimal;

@Builder
public record EarthquakeRequest(
        Long latitude,
        Long longitude,
        BigDecimal minMagnitude,
        Integer maxRadiusKm,
        String startTime,
        String endTime
) { }