package com.satheesh.weatherapi.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "weather_data")
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    private Double heatIndex;
    private String condition;

    public WeatherData() {}

    public WeatherData(LocalDate date, Double temperature, Double humidity,
                       Double pressure, Double heatIndex, String condition) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.heatIndex = heatIndex;
        this.condition = condition;
    }

    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public Double getHumidity() { return humidity; }
    public void setHumidity(Double humidity) { this.humidity = humidity; }
    public Double getPressure() { return pressure; }
    public void setPressure(Double pressure) { this.pressure = pressure; }
    public Double getHeatIndex() { return heatIndex; }
    public void setHeatIndex(Double heatIndex) { this.heatIndex = heatIndex; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
}