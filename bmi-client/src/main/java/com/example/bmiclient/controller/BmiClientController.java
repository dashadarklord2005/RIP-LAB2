package com.example.bmiclient.controller;

import com.example.bmiclient.model.BmiRequest;
import com.example.bmiclient.model.BmiResponse;
import com.example.bmiclient.service.BmiClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/client/bmi")
public class BmiClientController {

    private final BmiClientService bmiClientService;

    public BmiClientController(BmiClientService bmiClientService) {
        this.bmiClientService = bmiClientService;
    }

    @PostMapping("/calculate")
    public Mono<ResponseEntity<BmiResponse>> calculateBmi(@Valid @RequestBody BmiRequest request) {
        return bmiClientService.calculateBmi(request)
                .map(ResponseEntity::ok) // если успех - возвращаем 200 OK
                .defaultIfEmpty(ResponseEntity.badRequest().build()); // fallback
    }

    // Дополнительный эндпоинт для проверки работы клиента
    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.just("BMI Client is running!");
    }
}