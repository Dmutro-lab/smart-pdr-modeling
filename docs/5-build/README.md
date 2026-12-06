# Lab 5 — Build and check

## What was built

Implemented the use case **«Проходити тест»**: the client requests traffic-rule questions through the REST API, submits an answer, and receives the correctness result and score.

| File | What it is | Model it follows |
|---|---|---|
| `src/main/java/ua/smartpdr1/smart_pdr1/model/Question.java` | Question model containing ID, text, answer options, and correct option | Lab 2 domain model |
| `src/main/java/ua/smartpdr1/smart_pdr1/service/TestService.java` | Checks answers and calculates test score | Lab 1 use case «Проходити тест» |
| `src/main/java/ua/smartpdr1/smart_pdr1/controller/TestController.java` | REST endpoints for retrieving questions and checking answers | Lab 4 container architecture: API |
| `src/test/java/ua/smartpdr1/smart_pdr1/SmartPdr1ApplicationTests.java` | Unit tests for answer checking and score calculation | Lab 1 use case «Проходити тест» |

## How to run it

Requirements: Java 21 and Maven 3.10.2.

Start the application:

```bash
mvn spring-boot:run
```

Run automated tests:

```bash
mvn test
```

### Successful request

GET `http://localhost:8080/api/tests/questions`

Returns a list of questions with answer options.

POST `http://localhost:8080/api/tests/check`

Request:

```json
{
  "questionId": 1,
  "selectedOption": 1
}
```

Response:

```json
{
  "questionId": 1,
  "correct": true,
  "score": 1
}
```

### Incorrect answer

POST request with:

```json
{
  "questionId": 1,
  "selectedOption": 0
}
```

Returns `correct: false` and `score: 0`.

## The state machine in the code

The state machine from Lab 3 is not implemented in this iteration. The current implementation checks individual answers and calculates the score; it does not yet manage test-attempt states such as Created, InProgress, Submitted, Passed, and Failed.

## Code against the models

| # | In the models | In the code | Verdict | Decision |
|---|---|---|---|---|
| 1 | Student can take a test (Lab 1 use case) | API provides questions and answer-checking endpoint | Convergence | Keep |
| 2 | Question contains text and answer choices (Lab 2) | `Question` contains text, options, ID, and correct option | Convergence | Keep |
| 3 | API is a separate application container (Lab 4) | `TestController` exposes REST endpoints | Convergence | Keep |
| 4 | Test attempt has lifecycle states (Lab 3 state machine) | Attempt lifecycle and transitions are not implemented | Absence | Implement in a later iteration |
| 5 | Data is stored persistently (Lab 4 architecture) | Questions are currently hardcoded; H2 is configured but not used for question storage | Divergence | Implement persistence in a later iteration |
| 6 | User interacts with a web application (Lab 4 containers) | Only REST API is implemented; frontend is not included | Absence | Add frontend in a later iteration |

**What the comparison showed.** The core question-answering scenario is implemented and matches the use case and API architecture. The current build is a minimal backend prototype: test-attempt state management, persistent question storage, and the frontend remain future work. Automated unit tests confirm correct answer checking and score calculation.
