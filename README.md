# ParishConnect

## Church Parish Management System

ParishConnect is a web-based Church Parish Management System designed to help churches manage family registrations, parish member records, subscriptions, prayer requests, announcements and parish activities.

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- MySQL 8
- React
- Vite
- Maven

## Main Modules

1. Parish Management
2. Family Unit Management
3. Family Management
4. Member Management
5. Registration and Approval
6. Parish Directory
7. Prayer Requests and Thanksgiving
8. Annual Subscription Management
9. Announcements and Events
10. Parish Organizations
11. Reports and Administration

## Project Status

### Completed

- Project initialization and backend configuration with MySQL.
- Parish Management module, including Parish entity, repository, service, REST controller and API operations.
- Family Unit Management module, including Parish association, duplicate validation and REST API operations.
- Family Management module, including Family entity, Family Unit association, Head of Family association and REST API operations.
- Parent-child activation and deactivation rules across Parish, Family Unit and Family.
- Standardized exception handling and API error responses.
- Request validation using Jakarta Bean Validation.
- Transaction management in the service layer.

### Partially Implemented

- Member entity introduced to support the Head of Family association in Family Management.
- Member repository introduced to retrieve Members for Head of Family assignment.
- Member Management business logic, validation and REST APIs are pending.

### Planned

- Member Management.
- Registration and Approval.
- Parish Directory.
- Prayer Requests and Thanksgiving.
- Annual Subscription Management.
- Announcements and Events.
- Parish Organizations.
- Reports and Administration.

## Implemented REST API Endpoints

### Parish Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/parishes` | Create Parish |
| GET | `/api/parishes` | Retrieve all Parishes |
| GET | `/api/parishes/{id}` | Retrieve Parish by ID |
| PUT | `/api/parishes/{id}` | Update Parish |
| PATCH | `/api/parishes/{id}/deactivate` | Deactivate Parish |
| PATCH | `/api/parishes/{id}/activate` | Activate Parish |

### Family Unit Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/family-units` | Create Family Unit |
| GET | `/api/family-units` | Retrieve all Family Units |
| GET | `/api/family-units/parish/{parishId}` | Retrieve Family Units by Parish |
| GET | `/api/family-units/{id}` | Retrieve Family Unit by ID |
| PUT | `/api/family-units/{id}` | Update Family Unit |
| PATCH | `/api/family-units/{id}/deactivate` | Deactivate Family Unit |
| PATCH | `/api/family-units/{id}/activate` | Activate Family Unit |

### Family Management

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/families` | Create Family |
| GET | `/api/families` | Retrieve all Families |
| GET | `/api/families/{id}` | Retrieve Family by ID |
| GET | `/api/families/family-unit/{familyUnitId}` | Retrieve Families by Family Unit |
| PUT | `/api/families/{id}` | Update Family |
| PATCH | `/api/families/{familyId}/head/{memberId}` | Assign Head of Family |
| PATCH | `/api/families/{id}/deactivate` | Deactivate Family |
| PATCH | `/api/families/{id}/activate` | Activate Family |

Note: Final API testing of Head of Family assignment is pending Member Management.

## Business Rules

- Each Family belongs to exactly one Family Unit.
- Each Family Unit belongs to exactly one Parish.
- A Parish cannot be deactivated while it contains active Family Units.
- A Family Unit cannot be deactivated while it contains active Families.
- A Family cannot be activated under an inactive Family Unit.
- A Family Unit cannot be activated under an inactive Parish.
- Reactivating a parent does not automatically reactivate its children.
- Historical records are preserved through activation and deactivation rather than deletion.
- Only a Member whose life status is ALIVE and membership status is ACTIVE may be assigned as Head of Family. This validation will be enforced as part of Member Management.

## Development Milestones

The project is developed incrementally. Each completed milestone is preserved using a Git release tag so that the corresponding version can be checked out and studied independently.

| Version | Milestone | Status |
|---|---|---|
| v0.3.0 | Parish Management | Released |
| v0.4.0 | Family Unit Management | Planned |
| v0.5.0 | Family Management | Planned |
| v0.6.0 | Member Management | Planned |

Future milestones and version numbers may be adjusted as development progresses.

## Documentation

Project documentation is maintained in the `docs` directory.

## Development Approach

ParishConnect is developed incrementally.

Each development milestone is:

- Implemented and tested.
- Committed to Git.
- Documented in README.md and CHANGELOG.md.
- Tagged when the milestone is complete and released.

Git tags preserve stable versions of the project for future development, reference and teaching purposes.