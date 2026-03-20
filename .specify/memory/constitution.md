<!--
Sync Impact Report
Version change: template -> 1.0.0
Modified principles:
- Template Principle 1 -> I. Business-Readable Gherkin
- Template Principle 2 -> II. Independent & Deterministic UI Scenarios
- Template Principle 3 -> III. Stable Selectors & Waiting Discipline
- Template Principle 4 -> IV. Clear Page Responsibilities & Reuse
- Template Principle 5 -> V. Explicit Assertions, Configurable Execution & Reporting
Added sections:
- Automation Standards
- Delivery Workflow & Quality Gates
Removed sections:
- None
Templates requiring updates:
- ✅ .specify/templates/plan-template.md
- ✅ .specify/templates/spec-template.md
- ✅ .specify/templates/tasks-template.md
- ✅ .specify/templates/commands/*.md (not present; no updates required)
- ✅ Runtime guidance docs (none present; no updates required)
Follow-up TODOs:
- None
-->
# AUTO_FRONT_POM_FACTORY Constitution

## Core Principles

### I. Business-Readable Gherkin
All automated behavior MUST start with Gherkin that expresses business intent in
language a non-technical stakeholder can review. Scenarios MUST describe
observable outcomes and user goals, not clicks, locators, DOM structure, CSS
classes, or WebDriver mechanics. This keeps the suite useful as living
documentation and prevents requirements from drifting into implementation detail.

### II. Independent & Deterministic UI Scenarios
Every automated feature MUST include at least two independent scenarios, with at
least one positive flow and one negative flow. Each scenario MUST be runnable in
isolation, own its setup expectations, cleanly manage test data, and produce the
same result across repeated executions in the same environment. Order-dependent
tests, shared mutable state, and environment-coupled assumptions are prohibited
because they erode trust in release feedback.

### III. Stable Selectors & Waiting Discipline
UI interactions MUST use stable selectors owned by the application contract,
preferring dedicated test hooks or resilient business-facing attributes over
layout- or styling-driven locators. Synchronization MUST rely on explicit,
condition-based waiting through framework capabilities; fixed sleeps, brittle
timing assumptions, and implementation-coupled checks are prohibited. Stable
selection and disciplined waiting are mandatory because flaky tests are a
governance failure, not a tolerated maintenance cost.

### IV. Clear Page Responsibilities & Reuse
Page Object Model with Page Factory is the required abstraction for UI behavior.
Each page object MUST have a single clear responsibility, expose reusable
business-relevant actions or state queries, and hide raw WebDriver details from
step definitions. Assertions MUST NOT be buried as side effects inside page
actions. Shared behavior belongs in reusable page components or base utilities
only when it reduces duplication without obscuring intent.

### V. Explicit Assertions, Configurable Execution & Reporting
Every scenario MUST end in explicit assertions against business-visible outcomes,
with failures that explain what expectation was violated. Environment-specific
data such as URLs, credentials, browsers, and execution profiles MUST come from
externalized configuration, not hard-coded values. Serenity reports MUST remain a
first-class deliverable: steps, evidence, and outcomes MUST support fast failure
diagnosis and stakeholder review. The framework is only acceptable when it
produces trustworthy results and audit-friendly reporting.

## Automation Standards

- The approved automation stack is Java with Gradle, Serenity BDD, Cucumber,
  Selenium WebDriver, and the Page Object Model with Page Factory.
- Feature files MUST stay at the business level and map cleanly to independent
  user journeys.
- Each user story or capability under automation MUST define at least two
  executable scenarios: one positive and one negative.
- Selectors MUST be centralized in page objects or page components and reviewed
  for stability before merges.
- Assertions MUST validate business outcomes explicitly and remain separate from
  low-level interaction helpers.
- Test data, environment URLs, browser selection, and execution options MUST be
  configurable by environment or profile.
- Serenity output MUST be preserved as part of validation evidence for local and
  CI execution whenever automation changes are introduced.

## Delivery Workflow & Quality Gates

- New automation work MUST begin with a reviewed feature specification that
  states the business journey, success criteria, and the positive/negative
  scenario pair.
- Plans MUST document how independence, determinism, selector strategy,
  configuration, and reporting obligations will be satisfied before
  implementation begins.
- Tasks MUST be organized by user story so each capability can be built and
  validated independently, including feature files, step definitions, page
  objects, configuration changes, and Serenity evidence.
- Pull requests MUST reject brittle waits, implementation-coupled Gherkin,
  duplicated selector logic, ambiguous assertions, and hard-coded environment
  values.
- Merges require successful execution in the intended environment and Serenity
  reports that clearly show the changed scenarios and their outcomes.

## Governance

This constitution supersedes informal project habits for automation design and
delivery. Amendments MUST be made in the same change set as any dependent
template updates, include an updated Sync Impact Report, and be reviewed by
project maintainers before adoption.

Versioning follows semantic versioning for governance: MAJOR for incompatible
principle removals or redefinitions, MINOR for new principles or materially
expanded obligations, and PATCH for clarifications that do not change required
behavior.

Compliance review is mandatory in planning, specification, task generation,
implementation review, and merge approval. Any temporary exception MUST be
documented with scope, rationale, owner, and removal conditions in the relevant
artifact; undocumented exceptions are non-compliant.

**Version**: 1.0.0 | **Ratified**: 2026-03-19 | **Last Amended**: 2026-03-19
