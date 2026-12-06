# Lab 3 — Behavior

## Sequence diagram: UC2 Проходити тест

```mermaid
sequenceDiagram
    actor Student as Учень
    participant Web as Web App
    participant API
    participant DB as Database

    Student->>Web: Обирає тест і починає проходження
    Web->>API: POST /test-attempts
    API->>DB: Створити спробу тесту
    DB-->>API: TestAttempt зі статусом InProgress
    API-->>Web: Дані спроби та питання
    Web-->>Student: Показує питання тесту

    loop Для кожного питання
        Student->>Web: Обирає відповідь
        Web->>API: Надсилає відповідь
        API->>DB: Зберегти відповідь
        DB-->>API: Відповідь збережена
        API-->>Web: Підтвердження
    end

    Student->>Web: Завершує тест
    Web->>API: POST /test-attempts/{id}/submit
    API->>DB: Отримати відповіді та перевірити результат
    DB-->>API: Дані відповідей
    API->>API: Розрахувати бал і визначити результат
    API->>DB: Зберегти результат і статус
    DB-->>API: Результат збережено
    API-->>Web: Результат тесту
    Web-->>Student: Показує бал і правильні відповіді
```

How it follows the use case:

| Use case | In the diagram |
|---|---|
| Основний сценарій | Вибір тесту, показ питань, надсилання відповідей, завершення тесту та відображення результату |
| Розширення | Якщо питання залишено без відповіді, воно враховується як неправильне під час розрахунку результату |

## State machine: TestAttempt

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Created : create
    Created --> InProgress : start
    Created --> Failed : cancel
    InProgress --> Submitted : submit
    Submitted --> Passed : score meets threshold
    Submitted --> Failed : score below threshold
    Passed --> [*]
    Failed --> [*]
```

The states are the values of the enumeration `AttemptStatus` in the class diagram.

## State-event table

| State \ Event | start | cancel | submit |
|---|---|---|---|
| **Created** | → InProgress | → Failed | reject |
| **InProgress** | ignore | → Failed | → Submitted |
| **Submitted** | reject | reject | ignore |
| **Passed** | n/a | n/a | n/a |
| **Failed** | n/a | n/a | n/a |

## Findings

| # | Cell | What the table showed | Decision |
|---|---|---|---|
| **F1** | Submitted × submit | Повторне надсилання тесту могло призвести до повторного розрахунку або зміни результату | Заборонено повторне завершення спроби після переходу в Submitted; додано reject для повторного submit |

## Tests that follow from the model

| Test | Events | Expected | Covers |
|---|---|---|---|
| TC1 | create → start → submit → Passed | Спроба переходить у Passed, результат зберігається | the main path |
| TC2 | create → submit | Запит відхиляється, стан залишається Created | a reject cell |
