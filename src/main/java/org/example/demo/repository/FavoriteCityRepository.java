package org.example.demo.repository;

import org.example.demo.model.FavoriteCity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FavoriteCityRepository
        extends JpaRepository<FavoriteCity, Long> {
}

