# AUTO_FRONT_POM_FACTORY

UI automation workshop project for the FoodTech frontend located at `../FoodTech-Front2`.

## Stack

- Java 17
- Gradle
- Serenity BDD
- Cucumber
- Selenium WebDriver
- Page Object Model with Page Factory

## Covered Workshop Scope

The suite automates exactly two independent login scenarios:

- Successful login with valid credentials
- Rejected login with invalid credentials

Successful login is asserted with the `/mesero` route plus visible authenticated navigation containing `Mesero`.

Rejected login is asserted with the visible `Credenciales inválidas` message while remaining outside the authenticated landing area.

## Required Environment Variables

```bash
export APP_BASE_URL=http://localhost:5173
export AUTH_API_BASE_URL=http://localhost:8080
export LOGIN_USER_EMAIL="operator@example.com"
export LOGIN_USER_PASSWORD="<valid-password>"
export LOGIN_INVALID_PASSWORD="definitely-wrong-password"
export BROWSER=chrome
export HEADLESS=false
```

## Start the System Under Test

From `../FoodTech-Front2`:

```bash
npm install
npm run dev
```

Also ensure the backend auth API expected by the frontend is available at `http://localhost:8080`.

## Run the Automation

If Gradle Wrapper is present:

```bash
./gradlew clean test aggregate
```

You can also run with browser overrides:

```bash
./gradlew clean test aggregate -Dwebdriver.driver=chrome -Dheadless.mode=true
```

## Project Structure

```text
src/test/java/com/sofka/foodtech/
├── components/navigation/
├── data/
├── hooks/
├── models/
├── pages/
│   ├── base/
│   ├── login/
│   └── waiter/
├── runners/
├── stepdefinitions/login/
└── utils/

src/test/resources/
├── data/
├── features/login/
└── logback-test.xml
```

## Reporting

Serenity aggregate reports are generated after the test run and should be reviewed as the main execution evidence for the workshop.
