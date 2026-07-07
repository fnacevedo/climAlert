package climalert.clients;

import climalert.dto.WeatherApiResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WeatherApiClient {

    private static final String BASE_URL = "https://api.weatherapi.com/v1";
    private static final String API_KEY = System.getenv("WEATHER_API_KEY");
    private static final String LOCATION = "Buenos Aires";

    private final RestClient restClient;

    public WeatherApiClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl(BASE_URL)
                .build();
    }

    public WeatherApiResponse getCurrentWeather() {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/current.json")
                        .queryParam("key", API_KEY)
                        .queryParam("q", LOCATION)
                        .queryParam("aqi", "no")
                        .build())
                .retrieve()
                .body(WeatherApiResponse.class);
    }
}