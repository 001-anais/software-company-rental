# Project Instructions

## Project Context

This repository contains a university software engineering project for a housing rental platform.

The system allows:

- User registration.
- Property publication.
- Availability management.
- Accommodation search.
- Reservation management.
- Payment simulation.

The agent must only work with requirements explicitly defined in the project documentation and GitHub issues.

## Technology Stack

- Java
- Maven
- Spring Boot
- Spring Data JPA
- JUnit

## Architecture

Use a layered architecture:

Controller → Service → Repository → Persistence

Guidelines:

- Business logic must not be placed in controllers.
- Data access must be handled through repositories.
- Code should be modular and maintainable.
- Follow good object-oriented design practices.

## Development Process

Before implementing a task:

1. Read the related issue and its acceptance criteria.
2. Inspect the current repository structure.
3. Propose an implementation plan.
4. Identify affected components.
5. Identify risks and assumptions.
6. Wait for human review before implementation.

After implementation:

1. Build the project.
2. Execute relevant tests.
3. Explain the changes performed.
4. Report any unresolved problems.
5. Report any assumptions made.

## Restrictions

- Do not invent requirements.
- Do not silently modify the architecture.
- Do not remove tests to make the build pass.
- Do not approve or merge your own changes.
- Do not modify unrelated functionality.
- Do not generate fake test results.

## Quality Expectations

- Clear and readable code.
- Meaningful names for classes and methods.
- Minimal duplication.
- Traceability between issues and implemented code.
- Compliance with acceptance criteria.


---

## Skills

### Skill: Review persistence implementation

Use this skill when reviewing a change that adds or modifies persistence: JPA entities, repositories, services or the controllers that use them.

Review:

- Entities, repositories, services and controllers are placed in their own layer.
- Business logic is not placed in controllers.
- IDs, relationships and cardinalities of JPA entities are justified by the issue.
- Constraints such as `nullable` or `unique` match the rules described in the issue.
- Dependencies and H2/JPA configuration are changed only when the issue requires it.

Limits:

- Do not invent requirements or relationships.
- Do not expand the scope of the issue.
- Do not approve or integrate changes.
- The team runs `verify` and makes the final decision.

Output: a list of findings, each marked as OK, Problem or Doubt. Do not modify files.

### Skill: Review change before integration

Use this skill before a Pull Request is integrated into `main`. It prepares a more rigorous human review; it does not replace the reviewer.

Review:

- The related issue and its acceptance criteria.
- The diff is limited to the scope of the issue, with no unrelated or generated files (for example `target/`).
- The build was verified: report the real result of `.\mvnw.cmd verify`.
- Affected documentation: README, `docs/technical/README.md`, `AI_USAGE.md`, the AI sheet of the milestone and `docs/quality/QUALITY_PLAN.md`.
- Technical debt and known limitations introduced by the change.
- No credentials or sensitive data.

Limits:

- Do not approve the Pull Request.
- Do not merge.
- Do not hide failures or unresolved problems.

Output: a short summary for the human reviewer covering scope, build, documentation, debt and risks.