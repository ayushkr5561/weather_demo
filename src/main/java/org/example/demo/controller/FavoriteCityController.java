package org.example.demo.controller;

import jakarta.validation.Valid;
import org.example.demo.dto.AddFavoriteRequest;
import org.example.demo.dto.WeatherResponse;
import org.example.demo.model.FavoriteCity;
import org.example.demo.service.FavoriteCityService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
public class FavoriteCityController {

    private final FavoriteCityService service;

    public FavoriteCityController(FavoriteCityService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> add(@Valid
                                 @RequestBody AddFavoriteRequest request) {

        FavoriteCity city = service.addFavorite(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(city);
    }

    @GetMapping
    public List<WeatherResponse> all() {
        return service.getAllFavorites();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
