package climalert.services;

import climalert.models.WeatherRecord;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherMemoryService {

    private final List<WeatherRecord> history = new ArrayList<>();

    public void save(WeatherRecord weatherRecord) {
        history.add(weatherRecord);
    }

    public WeatherRecord getLastRecord() {
        if (history.isEmpty()) {
            return null;
        }

        return history.get(history.size() - 1);
    }

    public List<WeatherRecord> getHistory() {
        return history;
    }
}