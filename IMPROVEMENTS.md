Proposed and implemented code improvements

- Replace field injection with constructor injection in UserController to improve testability and immutability of dependencies.
- Remove duplicate, conflicting Liquibase changeSet and standardize table name to `users` (avoid reserved keyword `user` and case-sensitivity issues). Update JPA entity to match.
- Encapsulate fields in Currency domain object and add constructors/getters/setters for better Java bean practices.

Potential next improvements (not implemented)

- Introduce a service layer between controller and repository for business logic and to simplify unit testing.
- Add validation annotations for DTOs (e.g., name must be non-blank and within size limits) and centralize exception/validation handling.
- Add integration tests for REST endpoints and repository layer.
- Expand README with build/run instructions and example API requests.
- Consider using database-agnostic naming conventions and schema management (e.g., avoid reserved keywords, use snake_case plural table names).
