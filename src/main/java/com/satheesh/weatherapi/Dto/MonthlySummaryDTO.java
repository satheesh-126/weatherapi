package com.satheesh.weatherapi.dto;

public class MonthlySummaryDTO {

    private Double min;
    private Double max;
    private Double median;

    public MonthlySummaryDTO(Double min, Double max, Double median) {
        this.min = min;
        this.max = max;
        this.median = median;
    }

    public Double getMin() { return min; }
    public Double getMax() { return max; }
    public Double getMedian() { return median; }
}