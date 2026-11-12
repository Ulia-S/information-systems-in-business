# DECISIONS

## 1. Map вместо List для items
Ключ — инвентарный код (уникален по требованию). items.get(code) за O(1).
List потребовал бы линейного поиска и ручной проверки уникальности.
Хранение: Map<String, StockItem> items = new HashMap<>().

## 2. Резерв = 25
Константа StockItem.RESERVE = 25.
decrease(q) проверяет quantity - q >= RESERVE, иначе IllegalStateException.
Правило в модели — одна точка изменения.

## Границы
- q <= 0 -> IllegalArgumentException
- issue при остатке ниже резерва -> IllegalStateException
- повторный addItem с тем же code -> IllegalStateException