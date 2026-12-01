# TDD Craft Kata

A collection of Software Craftsmanship katas built in **Java 21 + JUnit 5** using strict **Red → Green → Refactor** Test-Driven Development, conventional commits, Pull Request reviews, and automated **GitHub Actions CI**.

## Craftsmanship Workflow
1. **Red (`test:`):** Write failing unit tests for a single user story.
2. **Green (`feat:`):** Write the minimal, clean implementation to pass all tests.
3. **Refactor (`refactor:`):** Improve naming, structure, and OOPS design while keeping all tests green.
4. **Review & CI:** Every change goes through a Pull Request and passes automated `mvn test` in GitHub Actions.

## Running Tests Locally
```bash
mvn test
```

## Katas Included
- **String Calculator** — Incremental parsing, custom delimiters, validation, and boundary rules (see [USER_STORIES.md](USER_STORIES.md)).
- **Expense & Debt Splitter** — Domain modeling, validation, and minimal-transaction settlement algorithm.
