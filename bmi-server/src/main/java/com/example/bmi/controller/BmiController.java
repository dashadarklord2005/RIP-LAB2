package com.example.bmi.controller;

import com.example.bmi.model.BmiRequest;
import com.example.bmi.model.BmiResponse;
import com.example.bmi.service.BmiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/bmi")
public class BmiController {

    private final BmiService bmiService;

    public BmiController(BmiService bmiService) {
        this.bmiService = bmiService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<BmiResponse> calculateBmi(@Valid @RequestBody BmiRequest request) {
        BmiResponse response = bmiService.calculateBmi(request);
        return ResponseEntity.ok(response);
    }
}