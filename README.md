# Кадры - Clean Architecture

Консольное мини-приложение на Java 17 для управления кадрами, реализованное с использованием принципов Clean Architecture (Ports & Adapters).

## Архитектура

Проект следует принципам Clean Architecture:

- **Domain Layer** (`domain.entity`, `domain.port`): Бизнес-логика и интерфейсы
- **Use Case Layer** (`usecase`): Реализация бизнес-сценариев
- **Adapter Layer** (`adapter.in`, `adapter.out`): Адаптеры для ввода/вывода

Все зависимости направлены внутрь: внешние слои зависят от внутренних, но не наоборот.

## Структура проекта

```
src/main/java/com/example/kadryclean/
├── domain/
│   ├── entity/          # Сущности (Employee, Order)
│   └── port/            # Интерфейсы (репозитории и use cases)
├── usecase/             # Интеракторы (реализация use cases)
├── adapter/
│   ├── in/console/      # Консольный контроллер
│   └── out/memory/      # In-memory репозитории
└── Main.java            # Точка входа
```

## Требования

- Java 17
- Maven 3.6+

## Сборка и запуск

### Сборка проекта

```bash
mvn clean package
```

### Запуск приложения

После сборки JAR-файл будет создан в `target/kadryclean-1.0-SNAPSHOT.jar`.

Запуск:

```bash
java -jar target/kadryclean-1.0-SNAPSHOT.jar
```

Или альтернативный способ:

```bash
java -cp target/kadryclean-1.0-SNAPSHOT.jar com.example.kadryclean.Main
```

## Функциональность

Приложение демонстрирует:

1. Добавление сотрудников
2. Просмотр списка сотрудников
3. Создание кадровых приказов (найм, увольнение)
4. Утверждение и отклонение приказов
5. Просмотр списка приказов с их статусами

## Пример вывода

```
=== Добавление сотрудников ===

=== Список сотрудников ===
[1] Иванов Иван (Инженер)
[2] Петров Пётр (Аналитик)

=== Создание приказов ===

=== Утверждение приказа id=1 ===
=== Отклонение приказа id=2 ===

=== Список приказов ===
[ORDER_1] EMP_ID=1 | TYPE=HIRING | STATUS=APPROVED
[ORDER_2] EMP_ID=2 | TYPE=DISMISSAL | STATUS=REJECTED
```

