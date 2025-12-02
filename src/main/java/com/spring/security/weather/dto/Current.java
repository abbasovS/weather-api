package com.spring.security.weather.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public record Current(
@JsonProperty("observation_time")
String observationTime,
Integer temperature,
@JsonProperty("weather_code")
Integer weatherCode,
@JsonProperty("weather_icons")
List<String> weatherIcons,
@JsonProperty("weather_descriptions")
List<String> weatherDescriptions,
@JsonProperty("wind_speed")
Integer windSpeed,
@JsonProperty("wind_degree")
Integer windDegree,
@JsonProperty("wind_description")
String windDescription,
Integer pressure,
Integer precip,
Integer humidity,
@JsonProperty("cloud_cover")
String cloudCover,

@JsonProperty("feels_like")
String feelsLike,
String windex,
String visibility,

@JsonProperty("is_day")
String isDay




) {
}
