package com.example.bmiclient.filter;

import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class LoggingFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        long startTime = System.currentTimeMillis();
        String path = exchange.getRequest().getPath().value();
        String method = exchange.getRequest().getMethod().name();

        System.out.println("Incoming request to BMI Client: " + method + " " + path);

        return chain.filter(exchange)
                .doOnSuccess(aVoid -> {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("BMI Client request processed: " + method + " " + path +
                            " - Status: " + exchange.getResponse().getStatusCode() +
                            " in " + duration + "ms");
                })
                .doOnError(throwable -> {
                    long duration = System.currentTimeMillis() - startTime;
                    System.out.println("BMI Client request failed: " + method + " " + path +
                            " in " + duration + "ms - Error: " + throwable.getMessage());
                });
    }
}