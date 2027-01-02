# Changelog

All significant project changes will be documented here.

## [Unreleased]

### Added

#### Project Setup
- Initial project requirements.
- Project documentation structure.
- Git learning documentation structure.
- Spring Boot backend initialized with Java 21 and MySQL.

#### Parish Management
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

#### Family Unit Management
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

#### Family Management
- Family entity with Family Unit and Head of Family associations.
- Family repository using Spring Data JPA.
- CreateFamilyRequest, UpdateFamilyRequest and FamilyResponse DTO records.
- Family service with create, retrieve, update, activate and deactivate operations.
- Family REST controller with resource-oriented endpoints.
- Family retrieval by Family Unit.
- Head of Family assignment endpoint.
- Validation to ensure a designated Head of Family belongs to the corresponding Family.
- Partial Family updates that preserve existing values when request fields are null.
- Parent-child activation and deactivation safeguards across Parish, Family Unit and Family.
- Validation preventing Family creation under an inactive Family Unit.
- Validation preventing Family Unit creation under an inactive Parish.
- Validation preventing Family activation under an inactive Family Unit.
- Validation preventing Family Unit activation under an inactive Parish.
- Historical record preservation through activation and deactivation instead of deletion.
- Dirty checking used for updates to existing managed entities within transactional service methods.

#### Member Management Preparation
- Member entity introduced to support the Head of Family association.
- Member repository introduced to retrieve Members for Head of Family assignment.
- Member Management business logic and REST APIs remain pending.

### Testing

#### Parish Management
- Successfully tested all eight Parish API operations using Postman.
- Verified successful responses, request validation and resource-not-found handling.

#### Family Unit Management
- Successfully tested Family Unit creation, retrieval, updating, activation and deactivation using Postman.
- Verified Parish-specific Family Unit retrieval.
- Verified duplicate Family Unit name and number rejection within the same Parish.
- Verified HTTP 409 Conflict responses for duplicate Family Unit creation.
- Verified that Family Units in different Parishes can use the same name and number.
- Successfully tested duplicate name and number validation during Family Unit updates.
- Verified that updating a Family Unit preserves its existing primary key.

#### Family Management
- Successfully tested Family creation, retrieval, updating and activation/deactivation using Postman.
- Verified Family retrieval by Family Unit.
- Verified partial Family updates preserve fields not included in the request.
- Verified HTTP 400 responses when attempting to deactivate a Parish containing active Family Units.
- Verified HTTP 400 responses when attempting to deactivate a Family Unit containing active Families.
- Successfully tested deactivation of Families, Family Units and their parent Parish after deactivating active children.
- Successfully tested reactivation of Parish, Family Unit and Family.
- Verified that reactivating a parent does not automatically reactivate its children.
- Verified that Family Units cannot be created or activated under an inactive Parish.
- Verified that Families cannot be created or activated under an inactive Family Unit.
- Head of Family assignment API testing deferred until Member Management is implemented.