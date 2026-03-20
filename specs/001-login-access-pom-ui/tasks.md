# Tasks: Login Access Baseline

**Input**: Design documents from `/specs/001-login-access-pom-ui/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: Automated UI scenarios are REQUIRED. This feature includes exactly two independent login scenarios inside User Story 1: one positive and one negative.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- `build.gradle`, `settings.gradle`, `gradle.properties`, `serenity.conf`, `README.md`
- `src/test/resources/features/login/**/*.feature`
- `src/test/java/com/sofka/foodtech/runners/*.java`
- `src/test/java/com/sofka/foodtech/stepdefinitions/login/*.java`
- `src/test/java/com/sofka/foodtech/pages/**/*.java`
- `src/test/java/com/sofka/foodtech/components/**/*.java`
- `src/test/java/com/sofka/foodtech/hooks/*.java`
- `src/test/java/com/sofka/foodtech/models/*.java`
- `src/test/java/com/sofka/foodtech/data/*.java`
- `src/test/java/com/sofka/foodtech/utils/*.java`
- `src/test/resources/data/**`

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Initialize the Java 17 + Gradle + Serenity + Cucumber automation project structure for the login workshop suite.

- [ ] T001 Create the Gradle project scaffold in `settings.gradle`, `build.gradle`, and `gradle.properties`
- [ ] T002 Configure Serenity, Cucumber, WebDriver defaults, and report settings in `serenity.conf` and `build.gradle`
- [ ] T003 [P] Create the automation package structure under `src/test/java/com/sofka/foodtech/` and `src/test/resources/`
- [ ] T004 [P] Add baseline resource placeholders in `src/test/resources/features/login/.gitkeep` and `src/test/resources/data/.gitkeep`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Build the shared automation foundation that all login scenarios depend on.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete.

- [ ] T005 Define environment and credential models in `src/test/java/com/sofka/foodtech/models/EnvironmentConfig.java` and `src/test/java/com/sofka/foodtech/models/Credentials.java`
- [ ] T006 [P] Implement environment and credential readers in `src/test/java/com/sofka/foodtech/utils/EnvironmentReader.java` and `src/test/java/com/sofka/foodtech/data/CredentialProvider.java`
- [ ] T007 [P] Implement shared wait and browser-state helpers in `src/test/java/com/sofka/foodtech/utils/WaitStrategies.java` and `src/test/java/com/sofka/foodtech/utils/StorageCleaner.java`
- [ ] T008 [P] Create reusable base UI abstractions in `src/test/java/com/sofka/foodtech/pages/base/BasePage.java`
- [ ] T009 Implement deterministic scenario setup hooks in `src/test/java/com/sofka/foodtech/hooks/ScenarioHooks.java`
- [ ] T010 Add environment-driven login test data defaults in `src/test/resources/data/login-test-data.properties`

**Checkpoint**: Foundation ready - User Story 1 can now be implemented and executed independently.

---

## Phase 3: User Story 1 - Access the application securely (Priority: P1) 🎯 MVP

**Goal**: Deliver the complete workshop login automation for one successful login and one rejected-credentials login against `../FoodTech-Front2`.

**Independent Test**: Run the login feature so the valid-credentials scenario reaches `/mesero` and shows authenticated navigation with `Mesero`, while the invalid-credentials scenario shows `Credenciales inválidas` and remains outside the authenticated area.

### Scenarios for User Story 1 (REQUIRED) ⚠️

- [ ] T011 [US1] Author the two business-readable login scenarios in `src/test/resources/features/login/login_access.feature`
- [ ] T012 [US1] Review `src/test/resources/features/login/login_access.feature` against the constitution for independence, explicit outcomes, and non-technical wording

### Implementation for User Story 1

- [ ] T013 [P] [US1] Implement the login page object in `src/test/java/com/sofka/foodtech/pages/login/LoginPage.java`
- [ ] T014 [P] [US1] Implement authenticated-state page objects in `src/test/java/com/sofka/foodtech/pages/waiter/WaiterLandingPage.java` and `src/test/java/com/sofka/foodtech/components/navigation/TopNavigationComponent.java`
- [ ] T015 [US1] Implement the Cucumber runner in `src/test/java/com/sofka/foodtech/runners/LoginAccessTestSuite.java`
- [ ] T016 [US1] Implement login step definitions in `src/test/java/com/sofka/foodtech/stepdefinitions/login/LoginAccessStepDefinitions.java`
- [ ] T017 [US1] Add explicit success and rejection assertions inside `src/test/java/com/sofka/foodtech/stepdefinitions/login/LoginAccessStepDefinitions.java` using the page query methods from `src/test/java/com/sofka/foodtech/pages/`
- [ ] T018 [US1] Execute the login feature through the configured Gradle/Serenity runner and review the generated Serenity evidence for the two scenarios

**Checkpoint**: User Story 1 is fully functional, independently testable, and satisfies the workshop requirement of one positive and one negative scenario.

---

## Phase 4: Polish & Cross-Cutting Concerns

**Purpose**: Finalize execution guidance, evidence quality, and whole-feature validation.

- [ ] T019 [P] Improve Serenity evidence quality and logging configuration in `serenity.conf` and `src/test/resources/logback-test.xml`
- [ ] T020 [P] Document workshop setup, environment variables, and execution steps in `README.md`
- [ ] T021 Run the full validation flow and confirm the final implementation matches `specs/001-login-access-pom-ui/spec.md`, `specs/001-login-access-pom-ui/plan.md`, and Serenity reporting output

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately.
- **Foundational (Phase 2)**: Depends on Setup completion - blocks User Story 1.
- **User Story 1 (Phase 3)**: Depends on Foundational completion.
- **Polish (Phase 4)**: Depends on User Story 1 completion.

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) and does not depend on any other user stories.

### Within User Story 1

- Write Gherkin before step-definition implementation.
- Complete login and authenticated page objects before finalizing step assertions.
- Keep success assertions tied to `/mesero` and visible `Mesero` navigation.
- Keep rejection assertions tied to visible `Credenciales inválidas` feedback.
- Preserve browser-storage cleanup and explicit waits throughout execution.

### Parallel Opportunities

- `T003` and `T004` can run in parallel after the Gradle skeleton is created.
- `T006`, `T007`, and `T008` can run in parallel once the foundational model files are defined.
- `T013` and `T014` can run in parallel after the feature scenarios are written.
- `T019` and `T020` can run in parallel after User Story 1 is stable.

---

## Parallel Example: User Story 1

```bash
# Parallel page-object work after Gherkin is approved
Task: "Implement login interactions in src/test/java/com/sofka/foodtech/pages/login/LoginPage.java"
Task: "Implement authenticated landing queries in src/test/java/com/sofka/foodtech/pages/waiter/WaiterLandingPage.java and src/test/java/com/sofka/foodtech/components/navigation/TopNavigationComponent.java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. **STOP and VALIDATE**: Run the successful and rejected login scenarios independently.
5. Review Serenity evidence before finishing the workshop increment.

### Incremental Delivery

1. Establish the Gradle + Serenity + Cucumber skeleton.
2. Add shared configuration, waits, browser cleanup, and credential providers.
3. Add the login feature, page objects, runner, and step definitions.
4. Finalize reporting quality and README guidance.
5. Re-run the full feature and verify alignment with the approved specification.

### Suggested MVP Scope

- **MVP**: Complete only User Story 1, since the feature contains one business capability with the required positive and negative scenario pair.

---

## Notes

- [P] tasks touch different files and do not depend on incomplete parallel tasks.
- All user-story tasks include the `[US1]` label for traceability.
- The two scenarios must stay independent and executable against the real login API.
- Prefer application-owned selectors (`#email`, `#password`, `#rememberMe`) and business-visible outcomes.
- Avoid fixed sleeps, hidden assertions, demo mode, and hard-coded credentials.
