package climalert.models;

import java.time.LocalDateTime;

public class WeatherRecord {

    private String locationName;
    private String country;
    private double temperatureCelsius;
    private int humidity;
    private String condition;
    private LocalDateTime recordedAt;

    public WeatherRecord(String locationName, String country, double temperatureCelsius, int humidity, String condition, LocalDateTime recordedAt) {
        this.locationName = locationName;
        this.country = country;
        this.temperatureCelsius = temperatureCelsius;
        this.humidity = humidity;
        this.condition = condition;
        this.recordedAt = recordedAt;
    }

    public String getLocationName() {
        return locationName;
    }

    public String getCountry() {
        return country;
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

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }
}