package com.spring.security.weather.repository;

import com.spring.security.weather.model.WeatherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface WeatherRepository extends JpaRepository<WeatherEntity , Long> {


    Optional<WeatherEntity> findFirstByRequestedCityNameOrderByUpdateTimeDesc(String city);
}
