package com.zowie.interview.livecoding.earthquake.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EarthquakeResponse(
        Long latitude,
        Long longitude,
        BigDecimal magnitude,
        LocalDateTime dateTime
) {}