package com.example.bmiclient.model;

import lombok.Data;

@Data
public class BmiResponse {
    private double bmi;
    private String category;
    private String recommendation;
}