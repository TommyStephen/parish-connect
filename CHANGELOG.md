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
- FamilyUnit entity with Parish association, unique constraints and lifecycle timestamps.
- FamilyUnit repository using Spring Data JPA.
- CreateFamilyUnitRequest and FamilyUnitResponse DTO records.
- Family Unit service with create, retrieve, update, activate and deactivate operations.
- Family Unit REST controller with resource-oriented endpoints.
- Parish-specific Family Unit retrieval.
- Duplicate Family Unit name and number validation within a Parish.
- Custom DuplicateResourceException for duplicate Family Unit records.
- HTTP 409 Conflict handling using the standardized ApiErrorResponse.
- Duplicate validation for Family Unit updates while preserving the existing primary key.

### Testing
- Successfully tested all eight Parish API operations using Postman.
- Verified successful responses, request validation and resource-not-found handling.
- Successfully tested Family Unit creation, retrieval, updating, activation and deactivation using Postman.
- Verified Parish-specific Family Unit retrieval.
- Verified duplicate Family Unit name and number rejection within the same Parish.
- Verified HTTP 409 Conflict responses for duplicate Family Unit creation.
- Verified that Family Units in different Parishes can use the same name and number.
- Successfully tested duplicate name and number validation during Family Unit updates.
- Verified that updating a Family Unit preserves its existing primary key.