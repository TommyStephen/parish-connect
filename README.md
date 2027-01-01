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

1. Family and Member Management
2. Family Unit Management
3. Registration and Approval
4. Parish Directory
5. Prayer Requests and Thanksgiving
6. Annual Subscription Management
7. Announcements and Events
8. Parish Organizations
9. Reports and Administration

## Project Status

### Completed

- Project initialization completed.
- Spring Boot backend initialized and configured with MySQL.
- Initial Parish Management module implemented.
- Parish REST API compilation successful.
- Parish API testing completed successfully (8 tests passed).
- Family Unit Management module implemented.
- Family Unit REST API compilation successful.
- Family Unit API testing completed successfully.
- Duplicate Family Unit name and number validation implemented.
- Custom exception handling for duplicate Family Units implemented using HTTP 409 Conflict.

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

## Documentation

Project documentation is maintained in the `docs` directory.

## Development Approach

ParishConnect is developed incrementally.

Each development milestone is:

- Implemented and tested.
- Committed to Git.
- Documented in README.md and CHANGELOG.md.
- Tagged when the milestone is complete and released.