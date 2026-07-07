package climalert.services;

import climalert.clients.WeatherApiClient;
import climalert.dto.WeatherApiResponse;
import climalert.models.WeatherRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class WeatherService {

    private final WeatherApiClient weatherApiClient;
    private final WeatherMemoryService weatherMemoryService;

    public WeatherService(WeatherApiClient weatherApiClient, WeatherMemoryService weatherMemoryService) {
        this.weatherApiClient = weatherApiClient;
        this.weatherMemoryService = weatherMemoryService;
    }

    public WeatherRecord fetchAndSaveCurrentWeather() {
        WeatherApiResponse response = weatherApiClient.getCurrentWeather();

        WeatherRecord weatherRecord = new WeatherRecord(
                response.location().name(),
                response.location().country(),
                response.current().temperatureCelsius(),
                response.current().humidity(),
                response.current().condition().text(),
                LocalDateTime.now()
        );

        weatherMemoryService.save(weatherRecord);

        return weatherRecord;
    }

    public WeatherRecord getLastWeatherRecord() {
        return weatherMemoryService.getLastRecord();
    }
}