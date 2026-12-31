# Changelog

All significant project changes will be documented here.

## [Unreleased]

### Added
- Initial project requirements.
- Project documentation structure.
- Git learning documentation structure.
- Spring Boot backend initialized with Java 21 and MySQL.
- Parish entity with encapsulated state and lifecycle timestamps.
- Parish repository using Spring Data JPA.
- Parish service with create, retrieve, update, activate and deactivate operations.
- Parish REST controller with resource-oriented endpoints.
- CreateParishRequest and ParishResponse DTO records.
- DTO-to-entity and entity-to-DTO conversion methods.
- Request validation using Jakarta Bean Validation.
- Global exception handling for resource-not-found and request-validation errors.
- Standardized API error response structure.
- Transaction management in the Parish service layer.

### Testing
- Successfully tested all eight Parish API operations using Postman.
- Verified successful responses, request validation and resource-not-found handling.