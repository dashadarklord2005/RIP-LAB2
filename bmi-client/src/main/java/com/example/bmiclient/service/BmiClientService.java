package com.example.bmiclient.service;

import com.example.bmiclient.model.BmiRequest;
import com.example.bmiclient.model.BmiResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;

@Service
public class BmiClientService {

    private final WebClient webClient;

    // Конструктор с WebClient.Builder для удобной настройки
    public BmiClientService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("http://localhost:8081") // URL сервиса B
                .build();
    }

    public Mono<BmiResponse> calculateBmi(BmiRequest request) {
        return webClient.post()
                .uri("/bmi/calculate") // эндпоинт сервиса B
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request) // передаем объект запроса
                .retrieve() // выполняем запрос
                .bodyToMono(BmiResponse.class) // преобразуем ответ в Mono<BmiResponse>
                .timeout(Duration.ofSeconds(5)) // таймаут 5 секунд
                .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(2))) // 3 попытки с задержкой 2 секунды
                .onErrorResume(e -> {
                    // Fallback в случае ошибки после всех попыток
                    System.err.println("Error after retries: " + e.getMessage());
                    BmiResponse fallback = new BmiResponse();
                    fallback.setBmi(0.0);
                    fallback.setCategory("Error");
                    fallback.setRecommendation("Service unavailable after retries");
                    return Mono.just(fallback);
                });
    }
}