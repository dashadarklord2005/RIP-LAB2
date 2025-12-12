# RIP-LAB2
# Лабораторная работа №2 - Реактивный BMI калькулятор
# Описание проекта
Этот проект состоит из двух микросервисов, реализующих расчет индекса массы тела (BMI) с использованием реактивного программирования в Spring Boot 3.5.8.

Сервис B (bmi-server) - REST-сервис, который принимает запросы с данными о весе и росте, вычисляет BMI и возвращает результат с рекомендациями. Специально реализован с неоптимальной логикой для последующего профилирования.

Сервис A (bmi-client) - реактивный веб-клиент, который отправляет запросы к Сервису B, используя Spring WebClient. Реализована обработка ошибок, повторные попытки (retry), таймауты и fallback-логика.

# Структура проекта
```
bmi-lab2/
├── bmi-server/          # Сервис B (REST-сервис для расчета BMI)
│   ├── src/main/java/com/example/bmi/
│   │   ├── BmiServerApplication.java
│   │   ├── controller/BmiController.java
│   │   ├── service/BmiService.java
│   │   ├── model/
│   │   │   ├── BmiRequest.java
│   │   │   └── BmiResponse.java
│   │   └── filter/LoggingFilter.java
│   └── pom.xml
│
└── bmi-client/          # Сервис A (клиент с WebClient)
    ├── src/main/java/com/example/bmiclient/
    │   ├── BmiClientApplication.java
    │   ├── controller/BmiClientController.java
    │   ├── service/BmiClientService.java
    │   ├── model/
    │   │   ├── BmiRequest.java
    │   │   └── BmiResponse.java
    │   └── filter/LoggingFilter.java
    └── pom.xml
```
# Требования
Java 17

Maven 3.8+

Spring Boot 3.5.8

Postman (для тестирования)

# Запуск сервисов
# Сервис B (сервер)
Перейдите в директорию bmi-server:
```
cd bmi-server
```
Запустите приложение:
```
mvn spring-boot:run
```
Сервис будет доступен по адресу: http://localhost:8081

# Сервис A (клиент)
Перейдите в директорию bmi-client:
```
cd bmi-client
```
Запустите приложение:
```
mvn spring-boot:run
```
Сервис будет доступен по адресу: http://localhost:8080

Важно: Запускайте сервисы в указанном порядке - сначала Сервис B, затем Сервис А.
# Тестирование через Postman

# 1. Прямой расчет BMI через Сервис B
Метод: POST

URL: http://localhost:8081/bmi/calculate

Body (raw, JSON):
```
{
    "weight": 70,
    "height": 1.75
}
```
Ожидаемый ответ:
```
{
    "bmi": 22.86,
    "category": "Normal weight",
    "recommendation": "Keep up the good work!"
}
```
<img width="960" height="563" alt="image" src="https://github.com/user-attachments/assets/fba1d089-aa36-4f28-ae2a-7080f41fe468" />

# 2. Расчет BMI через клиент (с использованием WebClient)
Метод: POST

URL: http://localhost:8080/client/bmi/calculate

Body (raw, JSON):
```
{
    "weight": 70,
    "height": 1.75
}
```
Ожидаемый ответ: аналогичный ответу от Сервиса B
<img width="723" height="543" alt="image" src="https://github.com/user-attachments/assets/6f86caac-6296-4d4b-8117-6f6593709ff7" />

# 3. Тестирование различных сценариев
Недостаточный вес:
```
{
    "weight": 50,
    "height": 1.75
}
```
<img width="628" height="561" alt="image" src="https://github.com/user-attachments/assets/32a682ea-f578-4a5a-b027-d260b9b21839" />

Избыточный вес:
```
{
    "weight": 90,
    "height": 1.75
}
```
<img width="630" height="534" alt="image" src="https://github.com/user-attachments/assets/ebe53aac-8fd6-40c4-9013-0b624a6ff663" />

Ожирение:
```
{
    "weight": 100,
    "height": 1.70
}
```
<img width="732" height="560" alt="image" src="https://github.com/user-attachments/assets/de93d01b-084a-41d0-9b74-0db586bf0d38" />

# 4. Тестирование обработки ошибок
Невалидные данные (отрицательный вес):
```
{
    "weight": -5,
    "height": 1.75
}
```
<img width="590" height="547" alt="image" src="https://github.com/user-attachments/assets/ec519b0b-fd62-4692-89f9-5fbc94b10e2c" />

Невалидные данные (нулевой рост):
```
{
    "weight": 70,
    "height": 0
}
```
<img width="562" height="544" alt="image" src="https://github.com/user-attachments/assets/e7d7b155-48ae-4860-80b5-542455d3d66c" />

# 5. Тестирование retry и fallback механизмов
Для тестирования механизма повторных попыток:

Остановите Сервис B

Отправьте запрос к Сервису А 

Наблюдайте в консоли Сервиса А 3 попытки подключения

После исчерпания попыток получите fallback-ответ:
```
{
    "bmi": 0.0,
    "category": "Error",
    "recommendation": "Service unavailable after retries"
}
```
<img width="902" height="82" alt="image" src="https://github.com/user-attachments/assets/18d15eb8-22a9-483c-ae7e-9ff96fc24b23" />

<img width="825" height="526" alt="image" src="https://github.com/user-attachments/assets/9dccda78-0ed3-48ef-964e-eedcd99c886e" />

# Особенности неоптимальной реализации (для последующего профилирования)
В Сервисе B (bmi-server) специально реализованы неэффективные алгоритмы, которые будут анализироваться в лабораторной работе:

# 1. Избыточное использование BigDecimal
Использование BigDecimal для простых арифметических операций вместо double

Установка излишней точности (10 знаков после запятой)

# 2. Многократные повторные вычисления
Выполнение 1000 дополнительных расчетов в цикле

Каждая итерация создает новые объекты BigDecimal

Бессмысленные операции сложения с микроскопическими значениями

# 3. Создание ненужных промежуточных коллекций
Список intermediateValues хранит 1001 значение

Коллекция заполняется, но не используется для конечного результата

Дополнительное потребление памяти

# 4. Отсутствие кэширования
Каждый запрос вызывает полный цикл вычислений

Даже при одинаковых входных данных все операции выполняются заново

# 5. Неоптимальные алгоритмы
Линейный поиск вместо хэш-таблиц

Многократные преобразования данных

Избыточные проверки условий

Мониторинг и логирование
Консольный вывод
При каждом запросе в консоли обоих сервисов отображается:

Входящий запрос (метод и путь)

Время обработки запроса

Статус ответа

# Параметры настройки
# Сервис B (bmi-server)
Порт: 8081

Контекст: /

Логирование: DEBUG уровень для пакета com.example.bmi

# Сервис A (bmi-client)
Порт: 8080

Контекст: /client/bmi

Таймаут запроса: 5 секунд

Количество повторных попыток: 3

Задержка между попытками: 2 секунды
