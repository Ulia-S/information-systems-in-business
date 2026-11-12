# DECISIONS

## Решение 1: отсутствие побочных эффектов в stream
Все методы `SalesAnalyticsService` возвращают новые коллекции через `collect`, `max`, `groupingBy`.

## Решение 2: порог крупной сделки в одном месте
`LARGE_DEAL_LIMIT = 500_000.0` объявлен только в `SalesAnalyticsService`.
