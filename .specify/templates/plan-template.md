# Implementation Plan: [FEATURE]

**Branch**: `[###-feature-name]` | **Date**: [DATE] | **Spec**: [link]
**Input**: Feature specification from `/specs/[###-feature-name]/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See
`.specify/templates/plan-template.md` for the execution workflow.

## Summary

[Extract from feature spec: primary requirement + technical approach from
research]

## Technical Context

<!--
  ACTION REQUIRED: Replace the content in this section with the technical details
  for the project. The structure here is presented in advisory capacity to guide
  the iteration process.
-->

**Language/Version**: [e.g., Java 17 or NEEDS CLARIFICATION]  
**Primary Dependencies**: [e.g., Gradle, Serenity BDD, Cucumber, Selenium
WebDriver or NEEDS CLARIFICATION]  
**Storage**: [e.g., N/A, fixture files, external test data service]  
**Testing**: [e.g., Serenity + Cucumber executed by Gradle]  
**Target Platform**: [e.g., Chrome on Linux CI, local developer browsers]  
**Project Type**: [e.g., UI automation suite]  
**Performance Goals**: [e.g., deterministic execution, actionable Serenity
reports]  
**Constraints**: [e.g., no brittle waits, stable selectors only, no
implementation-coupled Gherkin]  
**Scale/Scope**: [e.g., number of journeys, environments, browsers]

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- Gherkin remains business-readable and avoids locators, DOM details, and
  WebDriver mechanics.
- Every automated capability defines at least two independent scenarios with one
  positive flow and one negative flow.
- Selector strategy prefers stable application-owned hooks and avoids
  style/layout-driven locators.
- Waiting strategy uses explicit condition-based synchronization; fixed sleeps
  and timing assumptions are rejected.
- Page Object / Page Factory responsibilities are clear, reusable, and free of
  hidden assertions.
- Assertions are explicit, business-visible, and placed where failures are easy
  to diagnose.
- URLs, credentials, browsers, and profiles are externalized by environment.
- Serenity reporting requirements and validation evidence are included in the
  plan.

## Project Structure

### Documentation (this feature)

```text
specs/[###-feature]/
├── plan.md              # This file (/speckit.plan command output)
├── research.md          # Phase 0 output (/speckit.plan command)
├── data-model.md        # Phase 1 output (/speckit.plan command)
├── quickstart.md        # Phase 1 output (/speckit.plan command)
├── contracts/           # Phase 1 output (/speckit.plan command)
└── tasks.md             # Phase 2 output (/speckit.tasks command - NOT created by /speckit.plan)
```

### Source Code (repository root)

<!--
  ACTION REQUIRED: Replace the placeholder tree below with the concrete layout
  for this feature. Keep only the paths used by the automation suite and extend
  them with real packages and files from the plan.
-->

```text
build.gradle[.kts]
gradle.properties
serenity.conf
src/
└── test/
    ├── java/
    │   └── [package]/
    │       ├── runners/
    │       ├── stepdefinitions/
    │       ├── pages/
    │       ├── components/
    │       ├── questions/
    │       ├── tasks/
    │       └── utils/
    └── resources/
        ├── features/
        ├── data/
        └── drivers/
```

**Structure Decision**: [Document the selected structure and reference the real
directories captured above]

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| [e.g., temporary selector fallback] | [current need] | [why stable hook is not yet available] |
| [e.g., environment-specific workaround] | [specific problem] | [why standard config path is insufficient] |
