package com.zowie.interview.livecoding.earthquake.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EarthquakeApiResponse(List<Feature> features) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Feature(Properties properties, Geometry geometry) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Properties(Double mag, Long time) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Geometry(List<Double> coordinates) {}
}