package climalert.services;

import climalert.models.WeatherAlert;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final String[] RECIPIENTS = {
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com",
            "fegnus@frba.utn.edu.ar"
    };

    private final JavaMailSender javaMailSender;

    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendWeatherAlert(WeatherAlert alert) {
        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(RECIPIENTS);
        message.setSubject("Alerta climatica - Climalert");
        message.setText(buildEmailBody(alert));

        javaMailSender.send(message);
    }

    private String buildEmailBody(WeatherAlert alert) {
        return "Se detectaron condiciones climaticas criticas.\n\n"
                + "Detalle del clima:\n"
                + "Ubicacion: " + alert.getLocationName() + "\n"
                + "Temperatura: " + alert.getTemperatureCelsius() + " C\n"
                + "Humedad: " + alert.getHumidity() + "%\n"
                + "Condicion: " + alert.getCondition() + "\n"
                + "Fecha de alerta: " + alert.getCreatedAt();
    }
}
