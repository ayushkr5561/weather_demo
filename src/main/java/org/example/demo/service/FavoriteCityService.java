package org.example.demo.service;

import org.example.demo.dto.AddFavoriteRequest;
import org.example.demo.dto.WeatherResponse;
import org.example.demo.model.FavoriteCity;
import org.example.demo.repository.FavoriteCityRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FavoriteCityService {

    private final FavoriteCityRepository repository;
    private final WeatherClientService weatherClient;

    public FavoriteCityService(FavoriteCityRepository repository,
                               WeatherClientService weatherClient) {
        this.repository = repository;
        this.weatherClient = weatherClient;
    }

    public FavoriteCity addFavorite(AddFavoriteRequest request) {

        validateThresholds(request.getMinTemp(), request.getMaxTemp());

        WeatherResponse weather =
                weatherClient.fetchWeather(request.getCity());

        FavoriteCity city = new FavoriteCity();
        city.setCityName(request.getCity());
        city.setMinTempAlert(request.getMinTemp());
        city.setMaxTempAlert(request.getMaxTemp());
        city.setLastKnownTemp(weather.getTemperature());
        city.setAlert(isAlert(
                weather.getTemperature(),
                request.getMinTemp(),
                request.getMaxTemp()
        ));
        city.setLastUpdated(LocalDateTime.now());

        return repository.save(city);
    }

    public List<WeatherResponse> getAllFavorites() {

        return repository.findAll()
                .stream()
                .map(city -> {

                    WeatherResponse weather =
                            weatherClient.fetchWeather(city.getCityName());

                    boolean alert =
                            isAlert(
                                    weather.getTemperature(),
                                    city.getMinTempAlert(),
                                    city.getMaxTempAlert()
                            );

                    city.setLastKnownTemp(weather.getTemperature());
                    city.setAlert(alert);
                    city.setLastUpdated(LocalDateTime.now());

                    repository.save(city);

                    weather.setAlert(alert);
                    return weather;

                })
                .toList();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private boolean isAlert(double temp, Double min, Double max) {
        if (min != null && temp < min) return true;
        if (max != null && temp > max) return true;
        return false;
    }

    private void validateThresholds(Double min, Double max) {
        if (min != null && max != null && min >= max) {
            throw new IllegalArgumentException(
                    "minTemp must be less than maxTemp"
            );
        }
    }
}
