package climalert.scheduler;

import climalert.models.WeatherRecord;
import climalert.services.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherScheduler {

    private final WeatherService weatherService;

    public WeatherScheduler(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Scheduled(fixedRate = 300000)
    public void fetchWeatherEveryFiveMinutes() {
        WeatherRecord record = weatherService.fetchAndSaveCurrentWeather();

        System.out.println("Clima guardado: "
                + record.getLocationName()
                + " | Temp: " + record.getTemperatureCelsius()
                + " | Humedad: " + record.getHumidity()
                + " | Condicion: " + record.getCondition());
    }
}