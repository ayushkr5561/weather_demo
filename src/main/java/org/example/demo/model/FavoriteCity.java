package org.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "favorite_cities")
public class FavoriteCity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cityName;

    private Double minTempAlert;
    private Double maxTempAlert;

    private Double lastKnownTemp;

    @Column(nullable = false)
    private boolean alert;

    private LocalDateTime lastUpdated;

    public Long getId() {
        return id;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public Double getMinTempAlert() {
        return minTempAlert;
    }

    public void setMinTempAlert(Double minTempAlert) {
        this.minTempAlert = minTempAlert;
    }

    public Double getMaxTempAlert() {
        return maxTempAlert;
    }

    public void setMaxTempAlert(Double maxTempAlert) {
        this.maxTempAlert = maxTempAlert;
    }

    public Double getLastKnownTemp() {
        return lastKnownTemp;
    }

    public void setLastKnownTemp(Double lastKnownTemp) {
        this.lastKnownTemp = lastKnownTemp;
    }

    public boolean isAlert() {
        return alert;
    }

    public void setAlert(boolean alert) {
        this.alert = alert;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
