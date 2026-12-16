# SauceDemo QA Project

Manual and automated testing of the practice shop [saucedemo.com](https://www.saucedemo.com), by Biyoni Pietersz.

The project has two parts:

- **Manual testing** of all six built-in users, with test cases, results, bug reports and screenshot evidence.
- **Automated tests** (JUnit 5 + Selenium WebDriver, Page Object Model) for login and the Products page.

## At a glance

| | |
|---|---|
| Test cases | 26 (TC01 to TC26) |
| Users tested manually | 6 (standard, locked_out, problem, performance_glitch, error, visual) |
| Automated tests | 12 passing (5 login, 7 inventory) + 1 test that automates BUG-004 |
| Bug reports | 5 full reports (BUG-001 to BUG-005) |
| Other failures logged | 10 (OF-01 to OF-10) |
| Manual run | 15 Dec 2026, Microsoft Edge, Windows 11 |
| Results (test case x user) | 64 pass, 21 fail, 2 blocked, 1 not run |

## Main findings

| ID | Bug | User | Severity |
|---|---|---|---|
| BUG-001 | Last Name typing overwrites First Name, checkout cannot continue | problem_user | High |
| BUG-002 | Order cannot be completed: Finish fails or logs the user out | error_user | High |
| BUG-003 | Product name opens the wrong product page | problem_user | Medium |
| BUG-004 | Add to cart works on only 3 of 6 products and Remove does not work | problem_user, error_user | Medium |
| BUG-005 | Product prices are wrong and change on every page view | visual_user | Medium |

Full reports with steps, expected and actual results and screenshots: [docs/bug_reports.md](docs/bug_reports.md).

## How the documents fit together

Everything links by ID, so a result can be followed from the test case to the evidence:

```
Test case (TC16)  ->  Result per user  ->  Bug (BUG-004)  ->  Screenshot
test_cases.xlsx       test_cases.xlsx      bug_reports.md      docs/screenshots/
```

| File | What it contains |
|---|---|
| [docs/test_cases.xlsx](docs/test_cases.xlsx) | **Test Cases** (design), **Test Execution** (result for every test case and user), **Defects** (bugs and the test cases they failed), **Overview** |
| [docs/manual_test_execution.md](docs/manual_test_execution.md) | Step-by-step actual results (steps A to K) for each user |
| [docs/bug_reports.md](docs/bug_reports.md) | Bug reports and the smaller failures |
| [docs/screenshots/](docs/screenshots/README.md) | Evidence, one folder per test case (`test-cases/`), per user (`users/`) and per bug (`bugs/`) |

## Test design techniques used

- Equivalence partitioning (valid user, locked user, sort options, valid and empty input)
- Decision table (login: valid or invalid username and password, empty fields)
- Boundary value analysis (cart badge with 0, 1 and 6 items)
- Specification-based checks (shopping and checkout flow, totals calculation)
- Non-functional checks (response time with a stopwatch, visual comparison with the baseline user)
- Exploratory testing across all six user types, compared against `standard_user`

## Automated tests

Located in `src/test/java`:

```
base/   BaseTest             browser set-up and tear-down
pages/  LoginPage            Page Object for the Login page
        InventoryPage        Page Object for the Products page
tests/  LoginTest            TC01 to TC05
        InventoryTest        TC07 to TC13
        ProblemUserTest      BUG-004 / TC16 with problem_user (disabled: fails on purpose)
```

| Test class | Test cases | Result |
|---|---|---|
| LoginTest | TC01 to TC05 | 5 of 5 passed |
| InventoryTest | TC07 to TC13 | 7 of 7 passed |

`ProblemUserTest` automates BUG-004 for `problem_user`. It is marked `@Disabled` because it fails on purpose (the defect is in the application). Remove the annotation to see it fail.

The mapping between test cases and automated tests is in the "Automated test" column of the Test Cases sheet.

### Run the tests

Requirements: JDK 23, Maven and Google Chrome.

```
mvn test
```

Or open the project in IntelliJ IDEA and run `LoginTest` or `InventoryTest`.

## Tools

Java, JUnit 5, Selenium WebDriver, Maven, IntelliJ IDEA, Git and GitHub, Excel, Markdown.