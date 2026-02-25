package com.satheesh.weatherapi.controller;

import com.satheesh.weatherapi.dto.MonthlySummaryDTO;
import com.satheesh.weatherapi.model.WeatherData;
import com.satheesh.weatherapi.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    
    @PostMapping("/upload")
    public String uploadExcel(@RequestParam("file") MultipartFile file) {
        service.saveExcelData(file);
        return "Excel file uploaded and data stored successfully!";
    }

    @GetMapping("/date")
    public List<WeatherData> getWeatherByDate(@RequestParam String date) {
        return service.getWeatherByDate(date);
    }

    @GetMapping("/month")
    public List<WeatherData> getWeatherByMonth(@RequestParam int month) {
        return service.getWeatherByMonth(month);
    }

    @GetMapping("/year/{year}/summary")
    public Map<Integer, MonthlySummaryDTO> getYearlySummary(@PathVariable int year) {
        return service.getYearlyTemperatureSummary(year);
    }
}