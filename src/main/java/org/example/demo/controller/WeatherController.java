package org.example.demo.controller;

import org.example.demo.dto.WeatherResponse;
import org.example.demo.service.WeatherClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherClientService weatherClient;

    public WeatherController(WeatherClientService weatherClient) {
        this.weatherClient = weatherClient;
    }

    @GetMapping("/{city}")
    public WeatherResponse getWeather(@PathVariable String city) {
        return weatherClient.fetchWeather(city);
    }
}
