package com.spring.security.weather.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.security.weather.dto.WeatherDto;
import com.spring.security.weather.dto.WeatherResponse;
import com.spring.security.weather.model.WeatherEntity;
import com.spring.security.weather.repository.WeatherRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WeatherService {
//   http://api.weatherstack.com/current?access_key=2090d53818b67789d187b13d536ee50c
  private static final String API_URL = "http://api.weatherstack.com/current?access_key=2090d53818b67789d187b13d536ee50c&query=";
  private  final   WeatherRepository repository;
  private  final RestTemplate restTemplate;

  private final ObjectMapper objectMapper=new ObjectMapper();


  public WeatherDto getWeatherByCity(String city) {


    Optional<WeatherEntity> weatherEntityOptional=repository.findFirstByRequestedCityNameOrderByUpdateTimeDesc(city);

      return weatherEntityOptional.map(WeatherDto::convertor).orElseGet(() -> WeatherDto.convertor(getWeatherFromWeatherStack(city)));

  }


  private WeatherEntity getWeatherFromWeatherStack(String city) {
    ResponseEntity<String > responseEntity = restTemplate.getForEntity(API_URL + city, String.class);

      try {
          WeatherResponse weatherResponse=objectMapper.readValue(responseEntity.getBody(),WeatherResponse.class);
          return saveWeatherEntity(city,weatherResponse);
      } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
      }
  }

  private WeatherEntity saveWeatherEntity(String city,WeatherResponse weatherResponse) {
      DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

      WeatherEntity weatherEntity=new WeatherEntity(
              city
              ,weatherResponse.location().name()
              ,weatherResponse.location().country()
              ,weatherResponse.current().temperature(),
               LocalDateTime.now()
              ,LocalDateTime.parse(weatherResponse.location().localtime(),
              dateTimeFormatter));



      return repository.save(weatherEntity);
  }
}
