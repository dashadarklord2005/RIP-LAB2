package com.example.bmi.service;

import com.example.bmi.model.BmiRequest;
import com.example.bmi.model.BmiResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class BmiService {

    public BmiResponse calculateBmi(BmiRequest request) {
        // Неоптимальная логика: используем BigDecimal и многократные перерасчеты

        // Создаем список для хранения промежуточных значений (не нужен, но для наглядности неоптимальности)
        List<BigDecimal> intermediateValues = new ArrayList<>();

        // Переводим вес и рост в BigDecimal
        BigDecimal weight = BigDecimal.valueOf(request.getWeight());
        BigDecimal height = BigDecimal.valueOf(request.getHeight());

        // Вычисляем ИМТ: weight / (height * height)
        BigDecimal heightSquared = height.multiply(height);
        BigDecimal bmi = weight.divide(heightSquared, 10, RoundingMode.HALF_UP);

        // Добавляем в промежуточные значения
        intermediateValues.add(bmi);

        // Выполним 1000 повторных расчетов (бессмысленных) для имитации неоптимальности
        for (int i = 0; i < 1000; i++) {
            // Каждый раз создаем новые BigDecimal и пересчитываем
            BigDecimal tempWeight = weight.add(BigDecimal.valueOf(i * 0.000001));
            BigDecimal tempBmi = tempWeight.divide(heightSquared, 10, RoundingMode.HALF_UP);
            intermediateValues.add(tempBmi);
        }

        // Берем последнее значение (которое равно первоначальному плюс ничтожная погрешность)
        // но для демонстрации будем использовать первоначальное
        BigDecimal finalBmi = bmi;

        // Определяем категорию и рекомендации
        String category;
        String recommendation;

        if (finalBmi.compareTo(BigDecimal.valueOf(18.5)) < 0) {
            category = "Underweight";
            recommendation = "You need to gain weight.";
        } else if (finalBmi.compareTo(BigDecimal.valueOf(25)) < 0) {
            category = "Normal weight";
            recommendation = "Keep up the good work!";
        } else if (finalBmi.compareTo(BigDecimal.valueOf(30)) < 0) {
            category = "Overweight";
            recommendation = "You need to lose weight.";
        } else {
            category = "Obese";
            recommendation = "You need to lose weight and consult a doctor.";
        }

        BmiResponse response = new BmiResponse();
        response.setBmi(finalBmi.doubleValue());
        response.setCategory(category);
        response.setRecommendation(recommendation);

        return response;
    }
}