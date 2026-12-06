# Smart PDR

Smart PDR — інтерактивна вебплатформа для вивчення правил дорожнього руху України та підготовки до теоретичного іспиту. Система призначена для учнів, які хочуть підготуватися до складання іспиту на отримання водійського посвідчення, та адміністраторів, які керують навчальними матеріалами. Платформа дозволяє вивчати правила, проходити тематичні тести та пробні іспити, переглядати результати й відстежувати власний прогрес. Вона допомагає організувати підготовку в одному місці та оцінювати рівень знань без необхідності постійно користуватися різними ресурсами.

| | |
|---|---|
| **Author** | Івасюк Дмитро Іванович ІПЗ-32 |
| **Roles** | Учень, Адміністратор |
| **Main use case** | UC1 — Проходження тесту |
| **Entity with a life cycle** | TestAttempt: Created → InProgress → Submitted → Passed / Failed |
| **External system** | Ресурс тестових питань ГСЦ МВС |

## Labs

| Lab | What is in it | Page |
|---|---|---|
| 1 — Requirements | use case diagram; the specification of one use case | [docs/1-requirements](docs/1-requirements/README.md) |
| 2 — Structure and data | class diagram; ERD; how one maps to the other | [docs/2-structure](docs/2-structure/README.md) |
| 3 — Behavior | one sequence diagram; one state machine with its state-event table | [docs/3-behavior](docs/3-behavior/README.md) |
| 4 — Architecture | C4 model: system context and container views; one decision record | [docs/4-architecture](docs/4-architecture/README.md) |
| 5 — Build and check | the code of the main use case, and the code compared with the models | [docs/5-build](docs/5-build/README.md) |

How AI was used: [docs/ai-log.md](docs/ai-log.md).

## Business rules

The rules of your subject area that the system must keep, whoever uses it. Write two in Lab 1; add a row whenever you find another one (a guard or a time event of your state machine in Lab 3 is a business rule too).

| # | Rule |
|---|---|
| BR-1 | Результат завершеної спроби тестування зберігається в системі та не змінюється під час створення нових спроб. |
| BR-2 | Пропущене питання не зараховується як правильна відповідь під час обчислення результату тестування. |

<!-- Everything marked TODO is yours to replace. When a lab is finished, no TODO is left on its page. -->