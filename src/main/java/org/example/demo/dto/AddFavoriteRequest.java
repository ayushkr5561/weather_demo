package org.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class AddFavoriteRequest {

    @NotBlank
    private String city;

    private Double minTemp;
    private Double maxTemp;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getMinTemp() {
        return minTemp;
    }

    public void setMinTemp(Double minTemp) {
        this.minTemp = minTemp;
    }

    public Double getMaxTemp() {
        return maxTemp;
    }

    public void setMaxTemp(Double maxTemp) {
        this.maxTemp = maxTemp;
    }
}
