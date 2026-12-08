# AI Usage Log

This document records the relevant use of Artificial Intelligence during the project.

## Purpose

The objective of this document is to provide traceability and transparency regarding the use of AI tools throughout the software development process.

## Principles

- AI can propose solutions, but the team makes all final decisions.
- All generated content must be reviewed and understood.
- AI suggestions must be validated before integration.
- No AI-generated code will be accepted without human supervision.
- The development team remains responsible for all delivered work.

## Usage Template

For each significant use of AI, record:

### Date

yyyy-mm-dd

### Activity

Description of the delegated task.

### Tool

Name of the AI tool used.

### Context Provided

Information supplied to the AI.

### Proposal Generated

Summary of the proposed solution.

### Team Review

- Accepted:
- Modified:
- Rejected:

### Verification

- Build executed:
- Tests executed:
- Other checks performed:

### Final Decision

Summary of the adopted solution.

---

## Milestone 1 - Functional Development

### Date

2026-12-01

### Activity

Implementation of issue HU-03 "Consultar usuarios registrados" (#3): a list of registered users available at `GET /users`, separated from the registration form.

### Tool

Codex (ChatGPT extension for Visual Studio Code) was used as the agentic tool to propose and implement the change. Claude was used as a support tool to help draft the initial human plan and to review the resulting diff.

### Context Provided

- `AGENTS.md` and the repository structure (Spring Boot, Maven, JPA with H2, Thymeleaf).
- The issue text with its acceptance criteria.
- The out-of-scope items: login, authentication, roles and pagination.
- The instruction to propose a plan first, without modifying any file.

### Proposal Generated

A new `GET /users` route in `UserController`, a `users.html` template showing ID, name and email with a message when there are no users, and an optional link from the registration page. The agent proposed reusing `UserService.findAll()` and not touching `User`, `UserRepository` or `UserService`.

### Team Review

- Accepted: the `users.html` template with the empty-list message, reusing `findAll()`, not modifying the entity, repository and service, and the link from `register.html`.
- Modified: the route was moved to a new `UserListController`, because `UserController` is mapped with `@RequestMapping("/register")`. The users table was removed from `register.html` and the unused `users` model attributes were removed from `UserController`.
- Rejected: placing `GET /users` inside `UserController`.

### Verification

- Build executed: `.\mvnw.cmd verify` finished with `BUILD SUCCESS`.
- Tests executed: 1 (`contextLoads`), no failures. No specific tests exist yet for this feature.
- Other checks performed: review of `git diff`; manual checks of the valid case (registered user shown in `/users`), the controlled error (duplicate email rejected), the empty list message, and comparison of the listed data with the `USERS` table in the H2 console.

### Final Decision

The change was integrated with a dedicated controller. Known limitation: there is no authentication or role management yet, so `/users` can be opened by anyone and shows e-mail addresses. Login and roles are left for a future issue.

The full record is in `docs/ai/AI-01-hito-funcional.md` (Pull Request #18).

## Milestone 2 - Testing and Verification

Pending.

## Milestone 3 - Quality and Maintenance

Pending.

## Additional use - Unit tests for user registration (Session 6)

### Date

2026-12-08

### Activity

Design and implementation of the first unit tests for `UserService.register`.

### Tool

Claude, as a support tool (no agent was used).

### Context Provided

The registration rules, the Quality Plan and the test design techniques from the course material.

### Team Review

- Accepted: the test cases (valid, blank, duplicated and boundary values) and the Mockito approach.
- Modified: the case selection was decided by the responsible person; the email case-sensitivity case was left as a justified pending item.

### Verification

- `.\mvnw.cmd verify`: BUILD SUCCESS, 7 tests, 0 failures.
- Green, red, green check: removing the duplicate-email check made the corresponding test fail.

### Final Decision

Tests integrated. Documented in `docs/testing/TEST_PLAN.md`.