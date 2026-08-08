# Changelog

All notable changes to the Enterprise Financial Valuation Platform will be
documented in this file.

## [Unreleased]

### Added

- SLF4J logging API
- Logback logging implementation
- Centralized `logback.xml` configuration
- Logging initialization test

### Changed

- Updated development version to `0.1.4-SNAPSHOT`
- Replaced application startup console output with structured logging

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