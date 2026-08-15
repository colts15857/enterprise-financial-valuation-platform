# Changelog

All notable changes to the Enterprise Financial Valuation Platform will be
documented in this file.

## [Unreleased]

## [0.2.8]
### Added

- Application-level financial-data service
- Application runtime context
- Provider factory and composition boundary
- Complete offline application integration test
- API architecture regression tests
- Centralized provider construction

### Changed

- Updated development version to `0.2.8-SNAPSHOT`
- Application bootstrap now initializes financial-data dependencies
- Application services depend on `FinancialDataProvider`
- Provider-specific dependencies are isolated from service and valuation layers


## [0.2.7]
### Added

- `HttpTransport` network abstraction
- Deterministic test HTTP transport
- Reusable test HTTP-response factory
- Mocked FMP response tests
- Mocked Treasury response tests
- Provider mapping integration tests
- HTTP 402 regression tests
- HTTP 429 regression tests
- HTTP 5xx regression tests
- Malformed JSON regression tests
- Missing provider-field tests

### Changed

- Updated development version to `0.2.7-SNAPSHOT`
- `FmpApiClient` now depends on `HttpTransport`
- `TreasuryClient` now depends on `HttpTransport`
- JSON parsing failures now use `ApiResponseException`
- Automated API tests no longer require network connectivity


## [0.2.6]
### Added

- Centralized API error handler
- API authentication exception
- API subscription exception
- API not-found exception
- API rate-limit exception
- API server exception
- API response exception
- HTTP status translation tests

### Changed

- Updated development version to `0.2.6-SNAPSHOT`
- FMP API client now uses centralized HTTP error translation
- Treasury client now uses centralized HTTP error translation
- Provider mapping failures now use typed response exceptions


## [0.2.5]
### Added

- `FinancialDataProvider` abstraction
- `FmpProvider`
- FMP-to-domain-model mapping
- Company profile mapping
- Enterprise-value mapping
- Cash-flow statement mapping
- Income-statement mapping
- Balance-sheet mapping
- Treasury-provider integration
- Provider tests
- Manual provider smoke test

### Changed

- Updated development version to `0.2.5-SNAPSHOT`
- Application data access can now depend on provider abstractions
  instead of FMP-specific clients


## [0.2.4]
### Added

- Dedicated Treasury API client
- Latest 10-year Treasury-rate retrieval
- Treasury JSON validation
- Treasury-to-domain-model mapping
- Treasury client tests
- Manual live Treasury integration test

### Changed

- Updated development version to `0.2.4-SNAPSHOT`

## [0.2.3]
### Added

- `FmpApiClient`
- `FmpEndpoint`
- Company profile retrieval
- Enterprise-value retrieval
- Cash-flow statement retrieval
- Income-statement retrieval
- Balance-sheet retrieval
- FMP response validation
- FMP client construction tests
- Manual live FMP smoke-test runner

### Changed

- Updated development version to `0.2.3-SNAPSHOT`

## [0.2.2]
### Added

- Central Jackson JSON service
- Shared ObjectMapper configuration
- Java time-module support
- JSON tree parsing
- Typed JSON mapping
- JSON serialization
- JSON service unit tests

### Changed

- Updated development version to `0.2.2-SNAPSHOT`

## [0.2.1]
### Added

- Reusable HTTP service
- Simplified HTTP response model
- HTTPS-only request validation
- Request timeout handling
- HTTP transport tests

### Changed

- Updated development version to `0.2.1-SNAPSHOT`


## [0.1.8]
### Added

- Shared validation utilities
- Ticker normalization utility
- Validation utility tests
- Ticker validation tests

### Changed

- Updated development version to `0.1.8-SNAPSHOT`
- Consolidated duplicate model validation
- Standardized ticker normalization across domain models


## [0.1.7]
### Added

- Application bootstrap layer
- Foundation integration workflow
- Core-domain integration fixture
- Bootstrap tests
- Foundation integration tests

### Changed

- Updated development version to `0.1.7-SNAPSHOT`
- Simplified the main application entry point
- Moved startup orchestration into `ApplicationBootstrap`


## [0.1.6]
### Added

- Company profile domain model
- Enterprise-value capital structure model
- Cash-flow statement model
- Balance-sheet model
- Income-statement model
- Treasury-rate model
- DCF input model
- DCF result model
- Core model validation tests
- BigDecimal-based currency and share representation

### Changed

- Updated development version to `0.1.6-SNAPSHOT`


## [0.1.5]
### Added

- Root `EfvpException` application exception
- `ApiException`
- `ConfigurationException`
- `CacheException`
- `ValidationException`
- `ValuationException`
- Exception hierarchy unit tests
- Application-level exception handling

### Changed

- Updated development version to `0.1.5-SNAPSHOT`
- Configuration validation now uses EFVP-specific exceptions


## [0.1.4]
### Added

- SLF4J logging API
- Logback logging implementation
- Centralized `logback.xml` configuration
- Logging initialization test

### Changed

- Updated development version to `0.1.4-SNAPSHOT`
- Replaced application startup console output with structured logging


## [0.1.3]
### Added

- Root application configuration
- Dedicated FMP configuration
- Dedicated Treasury configuration
- Centralized DCF assumptions
- Environment-variable API-key support
- Configuration validation
- Configuration unit tests

### Changed

- Updated development version to `0.1.3-SNAPSHOT`
- Removed reliance on hard-coded API credentials
- Separated FMP and Treasury configuration responsibilities


## [0.1.2]
### Added

- Layered package architecture
- Package-level documentation
- Architecture validation test

### Changed

- Moved the application entry point into the `app` package
- Updated the development version to `0.1.2-SNAPSHOT`

## [0.1.1]
### Added

- Initial Maven project structure
- Java 17 compiler configuration
- JUnit 5 test configuration
- Base application entry point
- Initial repository documentation
- Software design blueprint