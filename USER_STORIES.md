# User Stories — TDD Craft Kata

This project follows **XP / TDD Ping-Pong** between two contributors:
- **Test Author (`test:` commits):** Writes failing JUnit 5 tests for one story at a time.
- **Implementer (`feat:` / `refactor:` commits):** Writes minimal passing code, opens a PR, and refactors after review.

---

## Kata 1: String Calculator
- **Story 1.1:** Empty string `""` returns `0`; single number `"5"` returns `5`.
- **Story 1.2:** Two comma-separated numbers `"1,2"` return their sum `3`.
- **Story 1.3:** Handle any amount of numbers (`"1,2,3,4"` → `10`).
- **Story 1.4:** Support newlines between numbers (`"1\n2,3"` → `6`).
- **Story 1.5:** Support custom single-char and multi-char delimiters (`"//;\n1;2"` → `3`, `"//[***]\n1***2***3"` → `6`).
- **Story 1.6:** Negative numbers throw `IllegalArgumentException` listing *all* negative numbers in the message.
- **Story 1.7:** Numbers greater than `1000` are ignored (`"2,1001"` → `2`).

---

## Kata 2: Expense & Debt Splitter
- **Story 2.1:** Add an expense with payer, total amount, and equal split among participants.
- **Story 2.2:** Reject invalid expenses (negative/zero amount, empty participants, unknown payer).
- **Story 2.3:** Compute minimal settlement transactions so everyone's net balance becomes zero.
