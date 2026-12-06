# Lab 4 — Architecture

The model is one text file: [workspace.dsl](workspace.dsl) (Structurizr DSL). Both pictures below are views of that one model, exported from it.

## System context view

![System context view](context.png)

## Container view

![Container view](containers.png)

| Container | Technology | What it is responsible for |
|---|---|---|
| **Web App** | HTML, CSS, JavaScript | Provides the user interface for learning traffic rules, taking tests, and viewing progress. |
| **API** | Python | Processes requests, applies business rules, validates answers, calculates test results, and communicates with the database. |
| **Database** | SQLite | Stores users, learning materials, questions, answer options, test attempts, answers, and results. |

## ADR-001 — Separate business logic into an API

**Status:** accepted

**Context.** The system supports test taking, answer validation, score calculation, and saving test attempts. These operations must follow consistent business rules, including treating unanswered questions as incorrect and preserving completed test results.

**Decision.** The API handles business logic and data operations separately from the Web App interface.

**Consequences.**

- ✓ Business rules and test result calculations are centralized.
- ✓ The interface and business logic can be developed separately.
- ✗ The system requires communication between the Web App and API, adding some implementation complexity.

**Alternatives that were rejected.** Implementing all business logic directly in the browser was rejected because users could manipulate client-side calculations and rules would not be centralized.