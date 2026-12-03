# TDD Craft Kata

[![Java CI with Maven](https://github.com/dna2001-stack/tdd-craft-kata/actions/workflows/ci.yml/badge.svg)](https://github.com/dna2001-stack/tdd-craft-kata/actions/workflows/ci.yml)
![Line Coverage](https://img.shields.io/badge/Line%20Coverage-100%25-brightgreen)
![Mutation Score](https://img.shields.io/badge/PITest%20Mutation%20Score-86%25-green)

A collection of Software Craftsmanship katas built in **Java 21 + JUnit 5** using strict **Red → Green → Refactor** Test-Driven Development, conventional commits, Pull Request reviews, and automated **GitHub Actions CI**.

## Craftsmanship Workflow
1. **Red (`test:`):** Write failing unit tests for a single user story.
2. **Green (`feat:`):** Write the minimal, clean implementation to pass all tests.
3. **Refactor (`refactor:`):** Improve naming, structure, and OOPS design while keeping all tests green.
4. **Quality Gates & CI:** Every Pull Request must pass Spotless formatting, JUnit 5 tests, JaCoCo coverage, and PITest mutation testing in GitHub Actions before merging into protected `main`.

## Running Tests & Quality Gates Locally
```powershell
# Windows (Maven Wrapper)
.\mvnw.cmd verify
.\mvnw.cmd pitest:mutationCoverage
```
```bash
# Linux / macOS
./mvnw verify
./mvnw pitest:mutationCoverage
```

## User-Story-to-Test Traceability

| Story | Requirement | Test Method(s) |
| :--- | :--- | :--- |
| **1.1** | Empty string returns `0`; single number returns its value | `StringCalculatorTest#returnsZeroForEmptyString`, `returnsNumberForSingleValue` |
| **1.2** | Two comma-separated numbers return their sum | `StringCalculatorTest#returnsSumForTwoCommaSeparatedNumbers` |
| **1.3** | Handle any amount of numbers | `StringCalculatorTest#returnsSumForMultipleNumbers` |
| **1.4** | Support newlines (`\n`) between numbers | `StringCalculatorTest#supportsNewlineBetweenNumbers` |
| **1.5** | Support single-char (`//;\n`) & multi-char (`//[***]\n`) custom delimiters | `StringCalculatorTest#supportsSingleCharCustomDelimiter`, `supportsMultiCharCustomDelimiter` |
| **1.6** | Negative numbers throw `IllegalArgumentException` listing all negatives | `StringCalculatorTest#throwsExceptionForSingleNegativeNumber`, `throwsExceptionListingAllNegativeNumbers` |
| **1.7** | Ignore numbers `> 1000` (and boundary `1000` + `0`) | `StringCalculatorTest#ignoresNumbersGreaterThanOneThousand`, `includesOneThousandExactly`, `allowsZeroAsNonNegativeNumber` |
| **2.1** | Add expense with payer, amount, and equal split | `ExpenseSplitterTest#splitsSingleExpenseEquallyAmongParticipants`, `accumulatesMultipleExpensesAcrossDifferentPayers` |
| **2.2** | Reject non-positive amounts, empty/null participants, and blank/unknown payer | `ExpenseSplitterTest#rejectsNonPositiveAmount`, `rejectsEmptyOrNullParticipants`, `rejectsBlankOrUnknownPayer` |
| **2.3** | Compute minimal settlement transactions so net balances reach zero | `ExpenseSplitterTest#computesMinimalSettlementTransactions`, `settlesMultiPersonGroupWithMinimalTransfers` |

## Katas Included
- **String Calculator** — Incremental parsing, custom delimiters, validation, and boundary rules ([USER_STORIES.md](USER_STORIES.md)).
- **Expense & Debt Splitter** — `BigDecimal` domain modeling, guard validation, and greedy two-pointer minimal settlement algorithm.
