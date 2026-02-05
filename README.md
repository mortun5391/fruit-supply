# Fruit Supply

Сервис приёмки поставок (яблоки/груши), учёта прайсов и отчёта по поступлениям.

## Стек
Java 21, Spring Boot 3.3.6, Spring Web, Data JPA, Validation, PostgreSQL (prod), H2 (тесты), Gradle, Springdoc OpenAPI.

## Запуск
1) БД (порт 5433): `docker compose up -d db`
2) Приложение: `./gradlew bootRun`  
   JDBC: `jdbc:postgresql://localhost:5433/fruitdb`, user/pass `fruit/fruit`
3) Без Postgres (in-memory): `SPRING_PROFILES_ACTIVE=h2 ./gradlew bootRun`

Swagger UI: http://localhost:8080/swagger-ui/index.html  
OpenAPI JSON: http://localhost:8080/v3/api-docs

## Функционал
- Поставщики и их прайсы по четырём видам продукции с периодами действия.
- Приёмка поставок: позиции с весом, цена подтягивается из актуального прайса на дату.
- Отчёт за период по поставщику и виду продукции с итогами веса и стоимости.

## Эндпоинты
- `GET/POST /api/suppliers`
- `GET/POST /api/suppliers/{id}/prices`
- `GET/POST /api/deliveries`
- `GET /api/reports/deliveries?from=YYYY-MM-DD&to=YYYY-MM-DD`
