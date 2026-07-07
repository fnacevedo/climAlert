package climalert.models;

import java.time.LocalDateTime;

public class WeatherAlert {

    private String locationName;
    private double temperatureCelsius;
    private int humidity;
    private String condition;
    private LocalDateTime createdAt;

    public WeatherAlert(String locationName, double temperatureCelsius, int humidity, String condition, LocalDateTime createdAt) {
        this.locationName = locationName;
        this.temperatureCelsius = temperatureCelsius;
        this.humidity = humidity;
        this.condition = condition;
        this.createdAt = createdAt;
    }

    public String getLocationName() {
        return locationName;
    }

    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }

    public int getHumidity() {
        return humidity;
    }

    public String getCondition() {
        return condition;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}