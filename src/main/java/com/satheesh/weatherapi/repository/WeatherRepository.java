package com.satheesh.weatherapi.repository;

import com.satheesh.weatherapi.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {

    List<WeatherData> findByDate(LocalDate date);

    List<WeatherData> findByDateBetween(LocalDate start, LocalDate end);
}