# Практическая работа 9

Небольшая складская система на Java: карточки позиций по инвентарному коду,
приход/выдача, поиск по категории и сводка по категориям.

## Что реализовано
- `StockItem` — позиция: code, name, category, quantity.
  Проверяет quantity >= 0, code/name не пустые. `decrease` не даёт уйти ниже резерва.
- `Category` — enum категорий (+ `PRINTER`).
- `SelfCheck` — минимальная проверка запуска.

## Вариант 4
`StockItem.RESERVE = 25`. В `decrease(q)` проверка: `quantity - q >= 25`,
иначе `IllegalStateException`. Правило в одном месте — в `StockItem`.

## Сборка и запуск (без Maven)
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ru.edu.pr06.SelfCheck