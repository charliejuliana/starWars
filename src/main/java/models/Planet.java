package models;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record Planet(
        String name,

        @JsonProperty("rotation_period")
        String rotationPeriod,

        @JsonProperty("orbital_period")
        String orbitalPeriod,
        long diameter,
        String climate,
        String gravity,
        String terrain,

        @JsonProperty("surface_water")
        String surfaceWater,
        String population,
        List<String> residents,
        List<String> films,
        String created,
        String edited,
        String url
) {
}