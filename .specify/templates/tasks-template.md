---

description: "Task list template for feature implementation"
---

# Tasks: [FEATURE NAME]

**Input**: Design documents from `/specs/[###-feature-name]/`
**Prerequisites**: plan.md (required), spec.md (required for user stories),
research.md, data-model.md, contracts/

**Tests**: Automated UI scenarios are REQUIRED. Every user story MUST include at
least two independent scenarios with one positive and one negative flow.

**Organization**: Tasks are grouped by user story to enable independent
implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Gradle + Serenity UI automation suite**:
  - `build.gradle[.kts]`, `gradle.properties`, `serenity.conf`
  - `src/test/resources/features/**/*.feature`
  - `src/test/java/**/runners/*.java`
  - `src/test/java/**/stepdefinitions/*.java`
  - `src/test/java/**/pages/*.java`
  - `src/test/java/**/components/*.java`
  - `src/test/java/**/questions/*.java`
  - `src/test/java/**/tasks/*.java`
  - `src/test/resources/data/**`
- Adjust paths to the concrete package structure from plan.md

<!--
  ============================================================================
  IMPORTANT: The tasks below are SAMPLE TASKS for illustration purposes only.

  The /speckit.tasks command MUST replace these with actual tasks based on:
  - User stories from spec.md (with their priorities P1, P2, P3...)
  - Feature requirements from plan.md
  - Feature files, page objects, step definitions, data needs, and config needs

  Tasks MUST be organized by user story so each story can be:
  - Implemented independently
  - Tested independently
  - Delivered as an MVP increment

  Generated tasks MUST preserve the constitution:
  - Business-readable Gherkin first
  - Positive + negative scenario pair per story
  - Stable selectors only
  - No brittle waits
  - Explicit assertions
  - Environment-based configuration
  - Serenity reporting evidence

  DO NOT keep these sample tasks in the generated tasks.md file.
  ============================================================================
-->

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and baseline automation structure

- [ ] T001 Create or confirm Gradle + Serenity + Cucumber project structure
- [ ] T002 Configure Serenity, WebDriver, and execution profiles in
      `build.gradle[.kts]`, `gradle.properties`, and `serenity.conf`
- [ ] T003 [P] Establish package structure for runners, step definitions, pages,
      components, questions, and tasks
- [ ] T004 [P] Create base environment configuration and test data directories in
      `src/test/resources/`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core automation infrastructure that MUST be complete before ANY
user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [ ] T005 Define selector strategy and stable locator conventions for the
      affected pages/components
- [ ] T006 [P] Implement shared driver/session/configuration utilities
- [ ] T007 [P] Implement base page/component abstractions with clear
      responsibilities and no hidden assertions
- [ ] T008 Implement reporting hooks or conventions needed for actionable
      Serenity evidence
- [ ] T009 Setup environment configuration management for URLs, credentials,
      browsers, and profiles

**Checkpoint**: Foundation ready - user story implementation can now begin in
parallel

---

## Phase 3: User Story 1 - [Title] (Priority: P1) 🎯 MVP

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Scenarios for User Story 1 (REQUIRED) ⚠️

- [ ] T010 [US1] Author business-readable positive and negative scenarios in
      `src/test/resources/features/[feature].feature`
- [ ] T011 [US1] Review scenarios for independence, determinism, and explicit
      expected outcomes before implementation

### Implementation for User Story 1

- [ ] T012 [P] [US1] Create or update page objects/components in
      `src/test/java/**/pages/` and `src/test/java/**/components/`
- [ ] T013 [P] [US1] Implement reusable tasks/questions or interaction helpers in
      `src/test/java/**/tasks/` or `src/test/java/**/questions/`
- [ ] T014 [US1] Implement step definitions in
      `src/test/java/**/stepdefinitions/`
- [ ] T015 [US1] Add explicit assertions for both positive and negative outcomes
- [ ] T016 [US1] Add or update runner configuration in
      `src/test/java/**/runners/`
- [ ] T017 [US1] Execute the story and review Serenity evidence for diagnostic
      quality

**Checkpoint**: At this point, User Story 1 should be fully functional and
testable independently

---

## Phase 4: User Story 2 - [Title] (Priority: P2)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Scenarios for User Story 2 (REQUIRED) ⚠️

- [ ] T018 [US2] Author business-readable positive and negative scenarios in
      `src/test/resources/features/[feature].feature`
- [ ] T019 [US2] Review selectors, waits, and assertions needed for deterministic
      execution

### Implementation for User Story 2

- [ ] T020 [P] [US2] Create or update page objects/components for the story
- [ ] T021 [P] [US2] Implement reusable tasks/questions or data helpers
- [ ] T022 [US2] Implement step definitions
- [ ] T023 [US2] Add explicit assertions and negative-path validation
- [ ] T024 [US2] Execute the story and review Serenity evidence

**Checkpoint**: At this point, User Stories 1 AND 2 should both work
independently

---

## Phase 5: User Story 3 - [Title] (Priority: P3)

**Goal**: [Brief description of what this story delivers]

**Independent Test**: [How to verify this story works on its own]

### Scenarios for User Story 3 (REQUIRED) ⚠️

- [ ] T025 [US3] Author business-readable positive and negative scenarios in
      `src/test/resources/features/[feature].feature`
- [ ] T026 [US3] Review scenario independence and configuration needs

### Implementation for User Story 3

- [ ] T027 [P] [US3] Create or update page objects/components for the story
- [ ] T028 [P] [US3] Implement reusable tasks/questions or data helpers
- [ ] T029 [US3] Implement step definitions
- [ ] T030 [US3] Add explicit assertions and negative-path validation
- [ ] T031 [US3] Execute the story and review Serenity evidence

**Checkpoint**: All user stories should now be independently functional

---

[Add more user story phases as needed, following the same pattern]

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] TXXX [P] Consolidate duplicated selectors or page behaviors
- [ ] TXXX Remove brittle waits and replace them with explicit synchronization
- [ ] TXXX [P] Improve environment/profile configuration coverage
- [ ] TXXX [P] Improve Serenity report quality or captured evidence
- [ ] TXXX Documentation updates for feature coverage or execution guidance
- [ ] TXXX Run full validation for impacted stories

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user
  stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - User stories can then proceed in parallel (if staffed)
  - Or sequentially in priority order (P1 → P2 → P3)
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No
  dependencies on other stories
- **User Story 2 (P2)**: Can start after Foundational (Phase 2) - May reuse US1
  assets but must remain independently testable
- **User Story 3 (P3)**: Can start after Foundational (Phase 2) - May reuse
  shared assets but must remain independently testable

### Within Each User Story

- Business-readable Gherkin MUST be authored before implementation
- Each story MUST include at least two scenarios: one positive and one negative
- Page objects/components before or alongside step definitions
- Assertions MUST be explicit and MUST validate business-visible outcomes
- Configuration updates MUST remain externalized by environment/profile
- Serenity evidence MUST be reviewed before declaring the story complete

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel
- All Foundational tasks marked [P] can run in parallel (within Phase 2)
- Once Foundational phase completes, all user stories can start in parallel (if
  team capacity allows)
- Page/component work and tasks/questions work within a story can run in
  parallel when they touch different files
- Different user stories can be worked on in parallel by different team members

---

## Parallel Example: User Story 1

```bash
# Launch page/component work in parallel:
Task: "Create login page object in src/test/java/.../pages/LoginPage.java"
Task: "Create reusable header component in src/test/java/.../components/Header.java"

# Launch reusable support work in parallel:
Task: "Implement business task in src/test/java/.../tasks/SubmitLogin.java"
Task: "Implement business question in src/test/java/.../questions/LoginErrorMessage.java"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Run the positive and negative scenarios independently
5. Review Serenity evidence before demo or merge

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Validate independently → Review Serenity report
3. Add User Story 2 → Validate independently → Review Serenity report
4. Add User Story 3 → Validate independently → Review Serenity report
5. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1
   - Developer B: User Story 2
   - Developer C: User Story 3
3. Stories complete and validate independently before integration

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story must be independently completable and testable
- Prefer stable selectors owned by the application contract
- Avoid fixed sleeps, hidden assertions, and hard-coded environment values
- Use page objects for UI behavior and keep Gherkin at the business level
