# Implementation Plan: Login Access Baseline

**Branch**: `001-login-access-pom-ui` | **Date**: 2026-03-19 | **Spec**: `/specs/001-login-access-pom-ui/spec.md`
**Input**: Feature specification from `/specs/001-login-access-pom-ui/spec.md`

## Summary

Create a Java 17 UI automation workshop suite with Gradle, Serenity BDD, Cucumber, and Selenium WebDriver to validate the existing login flow in `../FoodTech-Front2`. The suite will implement exactly two independent scenarios: one successful login using environment-managed valid credentials and one rejected-credentials login using the same identifier with an intentionally wrong password. The technical design uses Page Object Model + Page Factory, Serenity-managed WebDriver, environment-based configuration, resilient login selectors, explicit waits, and Serenity aggregate reporting. Successful login will be proven by reaching `/mesero` and seeing authenticated navigation with `Mesero`; rejected login will be proven by the visible `Credenciales inválidas` message while remaining out of the authenticated area.

## Technical Context

**Language/Version**: Java 17  
**Primary Dependencies**: Gradle, Serenity BDD, serenity-core, serenity-cucumber, Selenium WebDriver, JUnit platform integration provided by Serenity/Cucumber  
**Storage**: No application database; test data from environment variables plus small static resource files under `src/test/resources/data/`  
**Testing**: Serenity + Cucumber executed by Gradle with Serenity aggregate reports  
**Target Platform**: Chrome on Linux for local workshop execution, with optional headless execution for CI or unattended runs  
**Project Type**: UI automation suite  
**Performance Goals**: Two login scenarios run deterministically in the selected environment, pass repeatedly without fixed sleeps, and produce actionable Serenity evidence  
**Constraints**: Real login API only, exactly two independent scenarios, no protected-route scenario beyond login landing verification, stable selectors only, explicit waits only, environment-externalized URLs/credentials/browser settings, Page Object Model with Page Factory  
**Scale/Scope**: One feature, two scenarios, one primary browser profile (Chrome), one default target frontend (`http://localhost:5173`) and one default backend API (`http://localhost:8080`)

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

### Pre-Research Gate

- **PASS**: Gherkin remains business-readable and avoids locators, DOM details, and WebDriver mechanics.
- **PASS**: The feature defines exactly two independent scenarios with one positive login flow and one negative login flow.
- **PASS**: Selector strategy is based on application-owned IDs on the login form and business-visible authenticated navigation rather than style/layout selectors.
- **PASS**: Waiting strategy is condition-based and rejects fixed sleeps.
- **PASS**: Page responsibilities are separated into page objects, optional reusable components, hooks, and utilities without hidden assertions.
- **PASS**: Assertions stay explicit and business-visible: `/mesero` + `Mesero` navigation for success, `Credenciales inválidas` for rejection.
- **PASS**: URLs, credentials, browser choice, and execution mode are externalized by environment and Serenity configuration.
- **PASS**: Serenity reporting is part of the design and execution flow.

### Post-Design Gate

- **PASS**: Feature structure keeps Gherkin business-readable and maps cleanly to step definitions.
- **PASS**: The project structure preserves scenario independence through per-scenario setup hooks and storage cleanup.
- **PASS**: Locator guidance is centralized in login page objects/components and limited to stable IDs, labels, route state, and authenticated navigation text.
- **PASS**: Deterministic waits are defined around URL transitions, element visibility, and clickability instead of timer-based delays.
- **PASS**: The design keeps assertions in steps or dedicated query methods, not buried inside action methods.
- **PASS**: Configuration, test data, and reporting concerns are externalized and traceable.

## Project Structure

### Documentation (this feature)

```text
specs/001-login-access-pom-ui/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── login-access-ui-contract.md
└── tasks.md
```

### Source Code (repository root)

```text
build.gradle
settings.gradle
gradle.properties
serenity.conf
src/
└── test/
    ├── java/
    │   └── com/sofka/foodtech/
    │       ├── runners/
    │       │   └── LoginAccessTestSuite.java
    │       ├── hooks/
    │       │   └── ScenarioHooks.java
    │       ├── stepdefinitions/
    │       │   └── login/
    │       │       └── LoginAccessStepDefinitions.java
    │       ├── pages/
    │       │   ├── base/
    │       │   │   └── BasePage.java
    │       │   ├── login/
    │       │   │   └── LoginPage.java
    │       │   └── waiter/
    │       │       └── WaiterLandingPage.java
    │       ├── components/
    │       │   └── navigation/
    │       │       └── TopNavigationComponent.java
    │       ├── models/
    │       │   ├── Credentials.java
    │       │   └── EnvironmentConfig.java
    │       ├── data/
    │       │   └── CredentialProvider.java
    │       └── utils/
    │           ├── EnvironmentReader.java
    │           ├── WaitStrategies.java
    │           └── StorageCleaner.java
    └── resources/
        ├── features/
        │   └── login/
        │       └── login_access.feature
        ├── data/
        │   └── login-test-data.properties
        └── logback-test.xml
```

**Structure Decision**: Use a single automation package rooted at `com.sofka.foodtech` with clear separation between business-facing feature files, step definitions, login/authenticated page objects, reusable navigation component(s), hooks for deterministic setup, and utilities for configuration and wait policies. The suite stays intentionally small because the workshop scope is one capability with two scenarios, but the structure leaves room for additional features without mixing selectors, waits, and assertions.

## Phase 0: Research Outcomes

1. Confirm Serenity-compatible Gradle structure for a Java 17 Cucumber suite using page objects rather than screenplay.
2. Lock environment configuration keys for frontend URL, browser mode, and real credentials.
3. Validate the safest locator strategy available in `../FoodTech-Front2` without changing the SUT.
4. Define deterministic waiting rules that tolerate authenticated page background API activity.
5. Define Serenity reporting expectations for local workshop evidence.

**Outcome**: Resolved in `research.md` with no remaining `NEEDS CLARIFICATION` items.

## Phase 1: Design & Contracts

### Feature Design

- `login_access.feature` will contain exactly two scenarios:
  - Successful login with valid credentials.
  - Rejected login with invalid credentials.
- Step definitions will orchestrate business actions only: open access screen, sign in, verify admitted outcome, verify rejected outcome.
- `LoginPage` will own login form interactions and login-page queries.
- `WaiterLandingPage` and `TopNavigationComponent` will own authenticated-state queries so success assertions do not depend on volatile waiter data widgets.
- `ScenarioHooks` will clear browser storage before each scenario to guarantee independence.

### Configuration Design

- `serenity.conf` will define default environment properties:
  - `webdriver.driver = chrome`
  - configurable headless mode for CI/workshop execution
  - `webdriver.base.url` / custom `app.base.url`
  - explicit timeout values used by page objects
- Environment variables / system properties will supply:
  - `APP_BASE_URL` (default `http://localhost:5173`)
  - `AUTH_API_BASE_URL` (documented for environment readiness; used by operators, not directly by tests)
  - `LOGIN_USER_EMAIL`
  - `LOGIN_USER_PASSWORD`
  - optional `LOGIN_INVALID_PASSWORD` override; default fallback is a known wrong sentinel combined with the valid identifier
  - optional `BROWSER`, `HEADLESS`
- Serenity-managed WebDriver will control browser lifecycle; no custom driver binaries will be checked into the repository.

### Locator & Wait Design

- Prefer stable selectors already exposed by the SUT:
  - `#email`
  - `#password`
  - `#rememberMe`
  - submit button by visible text `Iniciar sesión`
  - authenticated navigation link text `Mesero`
  - invalid-login message text `Credenciales inválidas`
- Explicit wait rules:
  - wait for login form readiness before interaction
  - wait for submit button clickability before submitting
  - on success, wait for URL to contain `/mesero` and authenticated navigation to become visible
  - on rejection, wait for `Credenciales inválidas` to become visible and confirm the user is still outside authenticated navigation
- Do not wait on background waiter-page API traffic as a success condition; authenticated navigation and route state are the stable proof points.

### Reporting Design

- Gradle execution will produce Serenity HTML reports for stakeholder review.
- Step names and assertions will be phrased in business terms so report narratives match the workshop story.
- Failures must clearly distinguish environment-readiness problems from invalid-credentials behavior.

## Complexity Tracking

No constitution violations are expected or justified for this feature.
