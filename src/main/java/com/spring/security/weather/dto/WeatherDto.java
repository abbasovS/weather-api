package com.spring.security.weather.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.spring.security.weather.model.WeatherEntity;

import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherDto(
        String cityName,
        String country,
        Integer temperature,
        @JsonFormat(shape=JsonFormat.Shape.STRING,pattern = "yyyy-MM-dd HH:mm")
        LocalDateTime updatedTime
) {
   public static WeatherDto convertor(WeatherEntity from) {
        return new WeatherDto(
                from.getCityName(),
                from.getCountry(),
                from.getTemperature(),
                from.getUpdateTime());
    }

}
