# Lab Session 7: Defensive Coding Report

- **Name:** Muhammad Taha Rao
- **Roll No:** 69774
- **GitHub Repository:** https://github.com/MuhammadTahaRao/defensive-coding-lab

---

## Lab 1: Input Validation (`edu.lab.validation`)
- **What I did:** Implemented `Validator` with `requireNonBlank`, `requireLength` (2–50 chars), `requireInRange`, `parseIntInRange`, and `requireEmail`. Refactored `Registration.register()` to validate all inputs at the boundary and added 7 JUnit 5 tests in `ValidatorTest`.
- **Intentional failure triggered:** Passed `name = null`, `age = "twenty"`, `age = "-5"`, and `email = "abc"`. All were rejected early with clear `IllegalArgumentException` messages naming the offending field.
- **Key takeaway:** Validate at the boundary using allowlists and throw exceptions rather than returning `null`, and never echo secrets like passwords in error messages.

## Lab 2: Custom Exceptions (`edu.lab.exception`)
- **What I did:** Created a banking exception hierarchy with checked `BankException` as the base, `InsufficientFundsException` (with `getShortfall()`), `AccountNotFoundException`, `TransferFailedException` (with cause chaining), and unchecked `InvalidAmountException`. Implemented `Account`, `BankService`, and 5 JUnit tests in `BankServiceTest`.
- **Intentional failure triggered:** Triggered `TransferFailedException` by transferring `500` from an account holding `100`, preserving the root cause (`InsufficientFundsException: balance 50.00, requested 500.00`).
- **Hierarchy Diagram:**
```text
Exception
  └── BankException (checked)
        ├── InsufficientFundsException
        ├── AccountNotFoundException
        └── TransferFailedException

IllegalArgumentException (unchecked)
  └── InvalidAmountException
  Lab 3: try-with-resources (edu.lab.io)
What I did: Implemented ScoreReader.readLines, copy, and readLinesOld (manual try/finally for comparison). Implemented NoisyResource (AutoCloseable) and SuppressedDemo, plus @TempDir JUnit tests in ScoreReaderTest.

Intentional failure triggered: Ran SuppressedDemo with use(true) and use(false). Confirmed reverse closing order (close B before close A). With use(true), use failed: B was the main exception and both close failures were suppressed. With use(false), close failed: B became the main exception and close failed: A was suppressed.

Lab 4: Assertions (edu.lab.invariants)
What I did: Implemented SortedIntList with checkInvariant() and postcondition assertions, AssertionDemo with the side-effect experiment, and SortedIntListTest.

Intentional failure triggered: Ran AssertionDemo without -ea (counter = 0) and with -ea (counter = 1), demonstrating why assertions must never contain side effects or be used for public input validation.

Lab 5: SLF4J Logging (edu.lab.logging)
What I did: Configured src/main/resources/logback.xml with console and rolling file (logs/app.log) appenders, MDC (orderId), and parameterized logging in OrderService and Main. Added maskCard() so full card numbers are never logged. Added logs/ and target/ to .gitignore.

Intentional failure triggered: Placed order A-2 with amount -10.0, producing a WARN log in OrderService and an ERROR log with full stack trace in Main.

Capstone: Enrollment Importer (edu.lab.capstone)
Where all 5 techniques were used:

try-with-resources: Reading enrollments.csv (EnrollmentImporter) and writing import-report.txt (ReportWriter).

Input validation: Reused Validator inside RecordParser for non-blank fields, integer age (0–120), and email format.

Custom exceptions & chaining: Checked InvalidRecordException (carries line number & field) allows skipping bad rows; ImportException wraps IOException with its cause preserved.

Assertions: Verified imported + rejected == total and no duplicate studentId after processing.

SLF4J logging: Logged INFO start/end, DEBUG accepted rows (with masked emails via maskEmail), WARN rejected rows, and ERROR with stack trace for file failures.

Verification: All 8 JUnit tests in EnrollmentImporterTest pass, and running on enrollments.csv produces:

Total records: 5 | Imported: 2 | Rejected: 3 (3 (name), 4 (age), 5 (email)).