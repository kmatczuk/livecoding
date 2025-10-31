package com.zowie.interview.livecoding.earthquake.client;

import com.zowie.interview.livecoding.earthquake.dto.EarthquakeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EarthquakeHazardsClient {
    public List<EarthquakeResponse> getEarthquakes(long latitude, long longitude, BigDecimal minMagnitude) {
        String url = String.format("https://earthquake.usgs.gov/fdsnws/event/1/query?format=geojson" +
                "&starttime=2025-01-01&endtime=2025-10-31" +
                "&minmagnitude=%s" +
                "&latitude=%s&longitude=%s" +
                "&maxradiuskm=1000", minMagnitude, latitude, longitude);
        final EarthquakeApiResponse response = new RestTemplate().getForObject(url, EarthquakeApiResponse.class);

        if (response == null || response.features() == null) {
            return List.of();
        }

        return response.features().stream()
                .map(this::mapToEarthquakeResponse)
                .toList();
    }

    private EarthquakeResponse mapToEarthquakeResponse(EarthquakeApiResponse.Feature feature) {
        List<Double> coordinates = feature.geometry().coordinates();
        Double longitude = coordinates.get(0);
        Double latitude = coordinates.get(1);

        Double magnitude = feature.properties().mag();
        Long timeInMillis = feature.properties().time();

        return new EarthquakeResponse(
                latitude.longValue(),
                longitude.longValue(),
                BigDecimal.valueOf(magnitude),
                java.time.LocalDateTime.ofInstant(
                        java.time.Instant.ofEpochMilli(timeInMillis),
                        java.time.ZoneOffset.UTC
                )
        );
    }
}
