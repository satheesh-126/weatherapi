package com.satheesh.weatherapi.service;

import com.satheesh.weatherapi.model.WeatherData;
import com.satheesh.weatherapi.dto.MonthlySummaryDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface WeatherService {

    List<WeatherData> getWeatherByDate(String date);

    List<WeatherData> getWeatherByMonth(int month);

    Map<Integer, MonthlySummaryDTO> getYearlyTemperatureSummary(int year);

    void saveExcelData(MultipartFile file);
}