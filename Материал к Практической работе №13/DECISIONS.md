# DECISIONS

## Решение 1: одна формула пересечения + точное касание границ
`overlaps` реализован как `start.isBefore(bEnd) && bStart.isBefore(end)`.

## Решение 2: максимальная длительность = 8 ч 25 мин 
`MAX_DURATION = Duration.ofHours(8).plusMinutes(25)` — одна константа в `BookingService`.
Проверка в `validateInterval`: `d.compareTo(MIN_DURATION) < 0` и `d.compareTo(MAX_DURATION) > 0` — исключения.