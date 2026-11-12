# DECISIONS

## Решение 1: интерфейс DeliveryPolicy вместо switch
каждая формула — в своём классе, реализующем DeliveryPolicy.
DeliveryService не знает про EXPRESS/PICKUP, он работает через интерфейс.
Почему: новый способ — новый класс, сервис не меняется.

## Решение 2: вариант 4 — стоимость километра = 25
PER_KM = 25L в StandardPolicy, ExpressPolicy, DronePolicy.
Порог хранится в одном месте на способ.