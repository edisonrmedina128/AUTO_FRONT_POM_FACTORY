# Research: Login Access Baseline

## Decision 1: Use Serenity BDD with a conventional Page Object + Page Factory structure

- **Decision**: Implement the workshop suite with Java 17, Gradle, Serenity BDD, Cucumber, Selenium WebDriver, and Serenity page objects using Page Factory-style element mapping.
- **Rationale**: This matches the approved workshop stack, keeps the suite close to common Serenity UI automation patterns, and supports aggregate reporting without adding extra abstraction layers.
- **Alternatives considered**:
  - Screenplay pattern: rejected because the workshop explicitly requires Page Object Model + Page Factory.
  - Plain Selenium + TestNG/JUnit without Serenity: rejected because Serenity reporting is a project requirement.

## Decision 2: Externalize environment and credential configuration

- **Decision**: Read the frontend base URL, browser settings, and valid credentials from Serenity/environment configuration and environment variables.
- **Rationale**: The specification requires configurable execution with no hard-coded environment values. This also keeps secrets out of the repository and allows local or CI reuse.
- **Alternatives considered**:
  - Hard-coded localhost URLs and credentials in step definitions: rejected because it violates the constitution and prevents reuse.
  - Dedicated secrets file committed to the repo: rejected because credentials must remain externalized.

## Decision 3: Derive the negative credential case from the same valid identifier

- **Decision**: Build the invalid login input by reusing the valid login identifier and replacing the password with an intentionally wrong value.
- **Rationale**: This matches the approved clarification, isolates the failure to rejected credentials rather than unknown-user setup, and keeps the negative scenario deterministic.
- **Alternatives considered**:
  - Separate invalid account: rejected because it adds extra environment coordination and can fail for reasons unrelated to password rejection.
  - Demo mode: rejected because the clarified spec forbids it for this workshop.

## Decision 4: Use the SUT's existing stable login hooks and authenticated navigation signals

- **Decision**: Use `#email`, `#password`, `#rememberMe`, the `Iniciar sesión` button text, the error message `Credenciales inválidas`, the `/mesero` route, and authenticated navigation containing `Mesero` as the automation contract.
- **Rationale**: These are the most stable hooks currently exposed by `../FoodTech-Front2`. They are business-relevant and safer than Tailwind/CSS-based selectors.
- **Alternatives considered**:
  - CSS classes generated from layout/styling: rejected because they are brittle and implementation-coupled.
  - Deep waiter-page content such as task widgets or table data: rejected because those depend on additional backend traffic and are less stable than route + navigation.

## Decision 5: Use explicit waits tied to route and visible outcomes, not timers

- **Decision**: Wait for form readiness before input, wait for clickability before submit, then synchronize on either `/mesero` + authenticated navigation or visible invalid-credentials feedback.
- **Rationale**: The constitution prohibits fixed sleeps. This strategy stays deterministic even though the waiter view performs background API calls after login.
- **Alternatives considered**:
  - Fixed `sleep` calls after submit: rejected because they create flaky timing assumptions.
  - Waiting for waiter-view data loads: rejected because the workshop success criterion is authenticated entry, not backend task hydration.

## Decision 6: Treat missing backend/API availability as environment-readiness failure

- **Decision**: If the frontend or login backend is unavailable, the suite should fail as an environment-readiness issue instead of treating it as the negative login scenario.
- **Rationale**: The negative scenario must represent invalid credentials, not infrastructure failure.
- **Alternatives considered**:
  - Accept connection failures as a valid negative outcome: rejected because it would hide infrastructure issues and invalidate business meaning.

## Decision 7: Preserve a minimal but extensible project layout

- **Decision**: Organize the suite by feature and technical responsibility: business features, step definitions, page objects, reusable page components, hooks, configuration utilities, and test data.
- **Rationale**: The workshop only needs one feature today, but the structure should scale to future journeys without mixing selectors, waits, and assertions.
- **Alternatives considered**:
  - Put all classes in a single package: rejected because it scales poorly and obscures responsibilities.
  - Create overly granular packages for every single action: rejected because it adds ceremony without helping the two-scenario workshop.

## Decision 8: Use Serenity aggregate reports as the primary delivery artifact

- **Decision**: Run the suite through Gradle in a way that generates Serenity aggregate HTML reports for local review and CI evidence.
- **Rationale**: The constitution requires Serenity reports as a first-class output, and the workshop benefits from traceable business-readable execution evidence.
- **Alternatives considered**:
  - Console-only execution: rejected because it weakens auditability and stakeholder review.
  - Custom reporting layer: rejected because Serenity already provides the required capability.
