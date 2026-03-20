# Contract: Login Access UI Automation

## Purpose

Define the stable UI contract the automation suite will rely on for the two login workshop scenarios against `../FoodTech-Front2`.

## Entry Contract

- **Application entry URL**: `${APP_BASE_URL}/login`
- **Expected default environment**: frontend at `http://localhost:5173`
- **Expected backend readiness**: login API reachable at `http://localhost:8080/api/auth/login`
- **Precondition**: Browser storage is cleared before each scenario.

## Login Form Contract

| Element | Contract | Why it is acceptable |
|---|---|---|
| Identifier input | Element with `id="email"` | Application-owned ID on login form |
| Password input | Element with `id="password"` | Application-owned ID on login form |
| Remember me checkbox | Element with `id="rememberMe"` | Stable optional login control |
| Submit action | Button with visible text `Iniciar sesión` | Business-visible action label |

## Success Contract

After valid login:

1. The browser is redirected to a URL containing `/mesero`.
2. Authenticated top navigation is visible.
3. The navigation includes the visible option `Mesero`.
4. The scenario does **not** need to prove deeper waiter data loads to count as successful login evidence.

## Rejection Contract

After invalid login:

1. The browser remains outside authenticated success evidence.
2. A visible message `Credenciales inválidas` is displayed.
3. The negative result must come from wrong credentials, not from demo mode, network stubbing, or backend outage.

## Out of Scope Contract

The login workshop suite does not assert these behaviors in this feature:

- Registration flow
- Demo mode
- Logout
- Password recovery
- Separate protected-route redirect scenarios before login
- Waiter dashboard business operations after authentication

## Wait Contract

- Use explicit waits for form readiness, submit clickability, URL transition, and visible result state.
- Do **not** use fixed sleeps.
- Do **not** wait on non-essential post-login background polling requests as a success criterion.

## Failure Classification Contract

- Invalid credentials -> scenario failure/success is evaluated against visible rejection behavior.
- Unreachable frontend/backend or broken login response -> environment-readiness failure, not the negative login scenario.
