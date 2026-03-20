# Data Model: Login Access Baseline Automation

## 1. EnvironmentConfig

Represents the execution settings needed to run the workshop automation against a selected environment.

| Field | Type | Required | Description | Validation |
|---|---|---|---|---|
| appBaseUrl | String | Yes | Frontend URL under test | Must be a valid absolute URL; default `http://localhost:5173` |
| authApiBaseUrl | String | No | Documented backend API URL for readiness checks and operator setup | If supplied, must be a valid absolute URL; default documentation value `http://localhost:8080` |
| browser | String | Yes | Browser managed by Serenity | Allowed values: `chrome` initially |
| headless | Boolean | Yes | Whether execution runs headless | Defaults by environment/profile |
| explicitTimeoutSeconds | Integer | Yes | Shared wait timeout for UI conditions | Must be positive |

## 2. CredentialSet

Represents the login data used by the two workshop scenarios.

| Field | Type | Required | Description | Validation |
|---|---|---|---|---|
| identifier | String | Yes | Login identifier accepted by the app (`Email / Username`) | Must be non-empty |
| validPassword | String | Yes | Password for the valid login account | Must be non-empty |
| invalidPassword | String | Yes | Intentionally wrong password used for the negative scenario | Must differ from `validPassword` |
| source | String | Yes | Origin of the credential values | Must be `environment` |

**Relationship**: `invalidPassword` is paired with the same `identifier` as the valid credentials.

## 3. LoginPageContract

Represents the stable UI hooks used on the access screen.

| Field | Type | Required | Description |
|---|---|---|---|
| route | String | Yes | Login entry path: `/login` |
| emailInputId | String | Yes | `email` |
| passwordInputId | String | Yes | `password` |
| rememberMeId | String | No | `rememberMe` |
| submitLabel | String | Yes | `Iniciar sesión` |
| invalidCredentialsMessage | String | Yes | `Credenciales inválidas` |

## 4. AuthenticatedLandingEvidence

Represents the stable, user-visible signals that confirm successful authentication.

| Field | Type | Required | Description |
|---|---|---|---|
| targetRoute | String | Yes | `/mesero` |
| navigationVisible | Boolean | Yes | Authenticated top navigation is displayed |
| meseroOptionVisible | Boolean | Yes | The `Mesero` navigation option is displayed |

## 5. ScenarioResult

Represents the observable outcome for each workshop scenario.

| Field | Type | Required | Description |
|---|---|---|---|
| scenarioName | String | Yes | Business-readable scenario title |
| outcome | Enum | Yes | `AUTHENTICATED` or `REJECTED` |
| evidence | String | Yes | Summary of what was observed in the UI |
| environmentFailure | Boolean | Yes | Marks infrastructure/readiness failures separately from credential rejection |

## State Transitions

```text
Unauthenticated
  -> Authenticating
    -> Authenticated (URL contains /mesero and authenticated navigation is visible)
    -> Rejected (visible message: Credenciales inválidas)
    -> EnvironmentFailure (frontend/backend unavailable or login request cannot complete correctly)
```

## Business Rules Captured by the Model

1. Exactly two scenario outcomes are in scope: one `Authenticated`, one `Rejected`.
2. The negative scenario must reuse the valid identifier with a wrong password.
3. Success evidence is route + authenticated navigation, not deeper waiter-page data.
4. Storage must be cleaned before each scenario so prior authentication state cannot change the transition path.
