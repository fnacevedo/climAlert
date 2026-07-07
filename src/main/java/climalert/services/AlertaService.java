package climalert.services;

import climalert.models.WeatherAlert;
import climalert.models.WeatherRecord;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AlertaService {

    private final WeatherService weatherService;
    private final EmailService emailService;

    public AlertaService(WeatherService weatherService, EmailService emailService) {
        this.weatherService = weatherService;
        this.emailService = emailService;
    }

    public WeatherAlert analyzeLastWeatherRecord() {
        WeatherRecord lastRecord = weatherService.getLastWeatherRecord();

        if (lastRecord == null) {
            System.out.println("No hay datos climaticos para analizar.");
            return null;
        }

        if (lastRecord.getTemperatureCelsius() > 35 && lastRecord.getHumidity() > 60) {
            WeatherAlert alert = new WeatherAlert(
                    lastRecord.getLocationName(),
                    lastRecord.getTemperatureCelsius(),
                    lastRecord.getHumidity(),
                    lastRecord.getCondition(),
                    LocalDateTime.now()
            );

            System.out.println("ALERTA CLIMATICA GENERADA: "
                    + alert.getLocationName()
                    + " | Temp: " + alert.getTemperatureCelsius()
                    + " | Humedad: " + alert.getHumidity());

            emailService.sendWeatherAlert(alert);

            return alert;
        }

        System.out.println("Sin alerta climatica. Temp: "
                + lastRecord.getTemperatureCelsius()
                + " | Humedad: " + lastRecord.getHumidity());

        return null;
    }
}