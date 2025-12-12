package com.example.bmi.model;

import lombok.Data;
import jakarta.validation.constraints.Positive; // Изменили javax на jakarta

@Data
public class BmiRequest {
    @Positive(message = "Weight must be positive")
    private double weight;

    @Positive(message = "Height must be positive")
    private double height;
}