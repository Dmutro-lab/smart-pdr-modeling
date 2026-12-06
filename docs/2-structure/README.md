# Lab 2 — Structure and data

## Class diagram (domain model)

```mermaid
classDiagram
    direction LR

    class User {
        int id
        string fullName
        string email
        string passwordHash
        UserRole role
    }

    class UserRole {
        <<enumeration>>
        Student
        Admin
    }

    class Topic {
        int id
        string title
        string description
    }

    class Question {
        int id
        string text
        string explanation
    }

    class AnswerOption {
        int id
        string text
        boolean isCorrect
    }

    class TestAttempt {
        int id
        datetime startedAt
        datetime completedAt
        int score
        AttemptStatus status
    }

    class AttemptAnswer {
        int id
        boolean isCorrect
    }

    class AttemptStatus {
        <<enumeration>>
        Created
        InProgress
        Submitted
        Passed
        Failed
    }

    User --> UserRole
    AttemptStatus --> TestAttempt
    User "1" -- "0..*" TestAttempt : starts
    Topic "1" -- "0..*" Question : contains
    Question "1" -- "2..*" AnswerOption : has options
    TestAttempt "1" -- "0..*" AttemptAnswer : contains
    Question "1" -- "0..*" AttemptAnswer : answered in
    AnswerOption "1" <-- "0..*" AttemptAnswer : selected option
```

### How to read it

- Один користувач може створювати багато спроб тестування, але кожна спроба належить одному користувачу.
- Одна навчальна тема містить багато питань, а кожне питання належить одній темі.
- Одне питання має два або більше варіантів відповіді.
- Одна спроба тестування містить відповіді на питання, а кожна відповідь у спробі стосується одного конкретного питання.
- Один варіант відповіді може бути обраний у багатьох спробах, але кожен запис AttemptAnswer зберігає вибраний варіант для конкретної спроби.

A rule that the diagram cannot show: Один учень може відповісти на конкретне питання лише один раз у межах однієї спроби тестування. Це забезпечується унікальним обмеженням на пару attempt_id та question_id.

## ERD

```mermaid
erDiagram
    users ||--o{ test_attempts : starts
    topics ||--o{ questions : contains
    questions ||--|{ answer_options : has
    test_attempts ||--o{ attempt_answers : contains
    questions ||--o{ attempt_answers : answered_in
    answer_options ||--o{ attempt_answers : selected

    users {
        integer id PK
        varchar full_name
        varchar email UK
        varchar password_hash
        varchar role
    }

    topics {
        integer id PK
        varchar title
        text description
    }

    questions {
        integer id PK
        integer topic_id FK
        text question_text
        text explanation
    }

    answer_options {
        integer id PK
        integer question_id FK
        text option_text
        boolean is_correct
    }

    test_attempts {
        integer id PK
        integer user_id FK
        datetime started_at
        datetime completed_at
        integer score
        varchar status
    }

    attempt_answers {
        integer id PK
        integer attempt_id FK
        integer question_id FK
        integer selected_option_id FK
        boolean is_correct
    }
```

## From the class diagram to the ERD

| In the class diagram | In the ERD | Rule used |
|---|---|---|
| class `User` | table `users` | A class becomes a table; its name is plural and lower-case |
| class `Topic` | table `topics` | A class becomes a table with its own primary key |
| class `Question` | table `questions` | Each question is stored as a separate record and references its topic through a foreign key |
| class `AnswerOption` | table `answer_options` | Each answer option is stored separately and references its question |
| class `TestAttempt` | table `test_attempts` | Each test attempt is stored separately and references the user who started it |
| class `AttemptAnswer` | table `attempt_answers` | Association between a test attempt and a question is represented by a separate table containing selected answer and correctness |
| enumeration `UserRole` | column `users.role` | Enumeration values are stored in a column with a constrained set of values |
| enumeration `AttemptStatus` | column `test_attempts.status` | Lifecycle status is stored as a column with predefined allowed values |
| `TestAttempt "1" -- "0..*" AttemptAnswer` | `attempt_answers.attempt_id` FK | One-to-many: the foreign key is placed on the many side |
| `Question "1" -- "0..*" AttemptAnswer` | `attempt_answers.question_id` FK | One-to-many: each answer record references one question |

**A rule the ERD cannot express — and where it will be enforced:**

- A question must have at least two answer options. This rule will be validated in the application when creating or editing questions.
- A test attempt must not contain duplicate answers for the same question. This will be enforced using a unique constraint on `(attempt_id, question_id)` in the `attempt_answers` table.
- The score of a completed attempt must be calculated from the correctness of its submitted answers. This rule will be enforced in the application logic when submitting the test.