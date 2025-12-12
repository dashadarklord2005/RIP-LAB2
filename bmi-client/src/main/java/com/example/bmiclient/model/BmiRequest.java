package com.example.bmiclient.model;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BmiRequest {
    @Positive(message = "Weight must be positive")
    private double weight; // вес в кг

    @Positive(message = "Height must be positive")
    private double height; // рост в метрах
}