# Quickstart: Login Access Baseline Automation

## Prerequisites

- Java 17 installed
- Gradle available, or Gradle Wrapper added during implementation
- Chrome available on the execution machine
- `../FoodTech-Front2` frontend running on `http://localhost:5173`
- FoodTech backend auth API running on `http://localhost:8080`
- A valid reusable login account for the environment

## Environment Variables

Export the values required by the workshop suite:

```bash
export APP_BASE_URL=http://localhost:5173
export AUTH_API_BASE_URL=http://localhost:8080
export LOGIN_USER_EMAIL="operator@example.com"
export LOGIN_USER_PASSWORD="<valid-password>"
export LOGIN_INVALID_PASSWORD="definitely-wrong-password"
export BROWSER=chrome
export HEADLESS=false
```

`LOGIN_INVALID_PASSWORD` should remain intentionally wrong. If it is omitted, the implementation may derive a wrong fallback value from the valid credential set, but the plan assumes an explicit wrong-password override is preferred for clarity.

## Start the System Under Test

From `../FoodTech-Front2`:

```bash
npm install
npm run dev
```

Ensure the backend expected by `VITE_API_BASE_URL` is also running at `http://localhost:8080`.

## Execute the Automation Suite

From this repository root:

```bash
./gradlew clean test aggregate
```

Typical focused execution options during implementation:

```bash
./gradlew clean test -Dcucumber.filter.tags="@login"
./gradlew test aggregate -Dwebdriver.driver=chrome -Dheadless=true
```

## Expected Workshop Coverage

- One successful login scenario
- One rejected-credentials scenario
- Both scenarios runnable independently and repeatedly
- Serenity aggregate report generated after execution

## Evidence Review

After execution, review the Serenity report in the generated report directory (commonly `target/site/serenity/` or the Gradle-configured equivalent) and verify:

- The success scenario shows admission to `/mesero`
- The negative scenario shows the visible `Credenciales inválidas` outcome
- No scenario passed by relying on fixed sleeps or demo mode
