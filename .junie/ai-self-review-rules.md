# AI Self-Review Rules

## Spring Data JPA Best Practices

- Verify that `spring.jpa.open-in-view=false` is set in `application.properties` or `application.yml` to disable the OSIV (Open Session In View) filter.
- Verify that `spring.jpa.properties.hibernate.query.fail_on_pagination_over_collection_fetch=true` is set to prevent silent in-memory pagination.
- Flag any use of `findAll(Pageable)` or similar paginated queries that also fetch child collections (e.g., `@OneToMany`), as this causes in-memory pagination. The correct approach is:
    1. First query: fetch only paginated IDs.
    2. Second query: fetch entities with child collections using `join fetch` filtered by those IDs.
    3. Assemble a `PageImpl` from the results.
- Flag any JPQL or HQL query that loads a collection association without `join fetch` when the association will be accessed, as this causes N+1 SELECT issues.
- Ensure `@Transactional(readOnly = true)` is used on service methods that only read data.

## REST API Best Practices

- REST controllers should not contain business logic; delegate to a `@Service` class.
- Return proper HTTP status codes: `200 OK`, `201 Created`, `404 Not Found`, etc.
- Avoid exposing JPA entities directly as API responses; use DTOs instead.

## General Java Best Practices

- Prefer constructor injection over field injection (`@Autowired` on fields).
- Avoid raw types (e.g., `List` instead of `List<Post>`).
- All public service methods should have clear transactional boundaries (`@Transactional`).

## Testing Best Practices

- Integration tests should use Testcontainers for real database testing, not H2.
- Test data should be isolated per test using `@Sql` or `@Transactional` rollback.
- Avoid hardcoded assumptions about database state; always set up test data explicitly.