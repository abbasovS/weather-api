package com.spring.security.weather.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;



import java.time.LocalDateTime;

import static jakarta.persistence.GenerationType.*;

@Data
@Table
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WeatherEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    String requestedCityName;
    String cityName;
    String country;
    Integer temperature;
    LocalDateTime updateTime;
    LocalDateTime responseTime;


    public WeatherEntity() {

    }

    public WeatherEntity(String requestedCityName, String cityName, String country, Integer temperature, LocalDateTime updateTime, LocalDateTime responseTime) {
        this.requestedCityName = requestedCityName;
          this.cityName = cityName;
          this.country = country;
          this.temperature = temperature;
          this.updateTime = updateTime;
          this.responseTime = responseTime;


    }
}
