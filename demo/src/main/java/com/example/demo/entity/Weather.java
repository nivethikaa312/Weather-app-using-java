package com.example.demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "weather_data")
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;
    private Double temperature;
    private Double humidity;
    private Double pressure;
    private String condition;

    public Weather()
     {
        
     }

    public Weather(LocalDate date, Double temperature,
                   Double humidity, Double pressure,
                   String condition) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        this.condition = condition;
    }

    public Long getId() {
         return id; 
         }

    public LocalDate getDate() {
         return date; 
         }
    public void setDate(LocalDate date) { 
        this.date = date; 
        }

    public Double getTemperature() { 
        return temperature;
         }
    public void setTemperature(Double temperature) { 
        this.temperature = temperature; 
        }

    public Double getHumidity() { 
        return humidity; 
        }
    public void setHumidity(Double humidity) { 
        this.humidity = humidity; 
        }

    public Double getPressure() { 
        return pressure; 
        }
    public void setPressure(Double pressure) { 
        this.pressure = pressure; 
        }

    public String getCondition() {
         return condition; 
         }
    public void setCondition(String condition) { 
        this.condition = condition; 
        }
}