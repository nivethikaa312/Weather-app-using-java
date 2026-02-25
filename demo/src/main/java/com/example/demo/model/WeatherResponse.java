package com.example.demo.model;

import java.time.LocalDate;

public class WeatherResponse {

    private LocalDate date;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    private String condition;

    public WeatherResponse(LocalDate date, Double temperature,
                           Double humidity, Double pressure,
                           String condition) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.condition = condition;
    }

    public LocalDate getDate() { return date; }
    public Double getTemperature() { return temperature; }
    public Double getHumidity() { return humidity; }
    public Double getPressure() { return pressure; }
    public String getCondition() { return condition; }
}
 