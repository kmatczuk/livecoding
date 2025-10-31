package com.zowie.interview.livecoding.earthquake.controller;

import com.zowie.interview.livecoding.earthquake.client.EarthquakeHazardsClient;
import com.zowie.interview.livecoding.earthquake.dto.EarthquakeRequest;
import com.zowie.interview.livecoding.earthquake.dto.EarthquakeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/earthquakes")
public class EarthquakeController {

    private final EarthquakeHazardsClient earthquakeHazardsClient;
    // endpoint latitude, longitude, min magnitude
    // response: a list of location, magnitude, date and time of occurrence
    // max magnitude + limit
    // from the beginning of 2025

    @PostMapping
    public ResponseEntity<List<EarthquakeResponse>> getEarthquakes(@RequestBody EarthquakeRequest request) {
        return ResponseEntity.ok(
                earthquakeHazardsClient.getEarthquakes(request.latitude(), request.longitude(), request.minMagnitude()));
    }

}
