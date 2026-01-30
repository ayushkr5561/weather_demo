package org.example.demo.service;

import org.example.demo.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class WeatherClientService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse fetchWeather(String city) {

        String url = apiUrl + "?q=" + city + "&appid=" + apiKey + "&units=metric";

        ResponseEntity<Map<String, Object>> response =
                restTemplate.getForEntity(url, (Class<Map<String, Object>>) (Class<?>) Map.class);

        Map<String, Object> body = response.getBody();

        if (body == null) {
            throw new RuntimeException("Empty response from weather API");
        }

        Map<String, Object> main = (Map<String, Object>) body.get("main");
        List<Map<String, Object>> weatherList =
                (List<Map<String, Object>>) body.get("weather");

        if (main == null || weatherList == null || weatherList.isEmpty()) {
            throw new RuntimeException("Invalid weather API response");
        }

        Object tempObj = main.get("temp");
        double temp = ((Number) tempObj).doubleValue();

        String description =
                (String) weatherList.get(0).get("description");

        WeatherResponse dto = new WeatherResponse();
        dto.setCity(city);
        dto.setTemperature(temp);
        dto.setDescription(description);

        return dto;
    }
}
