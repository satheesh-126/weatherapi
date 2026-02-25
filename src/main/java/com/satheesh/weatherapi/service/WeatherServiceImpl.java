package com.satheesh.weatherapi.service;

import com.satheesh.weatherapi.dto.MonthlySummaryDTO;
import com.satheesh.weatherapi.model.WeatherData;
import com.satheesh.weatherapi.repository.WeatherRepository;
import com.satheesh.weatherapi.utils.ExcelHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;

    public WeatherServiceImpl(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<WeatherData> getWeatherByDate(String date) {
        LocalDate localDate = LocalDate.parse(date);
        return repository.findByDate(localDate);
    }

    @Override
    public List<WeatherData> getWeatherByMonth(int month) {
        return repository.findAll()
                .stream()
                .filter(data -> data.getDate().getMonthValue() == month)
                .collect(Collectors.toList());
    }

    @Override
    public Map<Integer, MonthlySummaryDTO> getYearlyTemperatureSummary(int year) {

        List<WeatherData> yearlyData = repository.findAll()
                .stream()
                .filter(data -> data.getDate().getYear() == year)
                .collect(Collectors.toList());

        Map<Integer, List<Double>> groupedByMonth =
                yearlyData.stream()
                        .collect(Collectors.groupingBy(
                                data -> data.getDate().getMonthValue(),
                                Collectors.mapping(WeatherData::getTemperature,
                                        Collectors.toList())
                        ));

        Map<Integer, MonthlySummaryDTO> result = new HashMap<>();

        for (Integer month : groupedByMonth.keySet()) {

            List<Double> temps = groupedByMonth.get(month);
            Collections.sort(temps);

            double min = temps.get(0);
            double max = temps.get(temps.size() - 1);
            double median = calculateMedian(temps);

            result.put(month, new MonthlySummaryDTO(min, max, median));
        }

        return result;
    }

    @Override
    public void saveExcelData(MultipartFile file) {
        try {
            List<WeatherData> weatherList =
                    ExcelHelper.excelToWeather(file.getInputStream());

            repository.saveAll(weatherList);

        } catch (Exception e) {
            throw new RuntimeException("Failed to store Excel data: " + e.getMessage());
        }
    }

    private double calculateMedian(List<Double> temps) {
        int size = temps.size();

        if (size % 2 == 0) {
            return (temps.get(size / 2 - 1) + temps.get(size / 2)) / 2.0;
        } else {
            return temps.get(size / 2);
        }
    }
}