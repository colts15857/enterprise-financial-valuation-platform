# Enterprise Financial Valuation Platform Roadmap

## Version 0.1 — Foundation

### Version 0.1.1 — Project Initialization ✅

- Maven project
- Java 17 configuration
- JUnit 5 configuration
- Repository documentation
- Base application entry point
- Git-ready project structure

### Version 0.1.2 — Package Architecture  ✅

- Application layer
- Configuration layer
- API layer
- Provider layer
- Cache layer
- Model layer
- Service layer
- Valuation layer
- Utility layer
- Exception layer

### Version 0.1.3 — Configuration System ✅

- API configuration
- Application configuration
- Environment variable support
- Validation

### Version 0.1.4 — Logging ✅

- SLF4J
- Logback
- Logging configuration
- Removal of direct console output

### Version 0.1.5 — Exception Hierarchy ✅

- ApplicationException
- ApiException
- CacheException
- ConfigurationException
- ValidationException
- ValuationException

### Version 0.1.6 — Core Models ✅

- CompanyProfile
- EnterpriseValue
- CashFlowStatement
- BalanceSheet
- IncomeStatement
- TreasuryRate
- DcfInput
- DcfResult

### Version 0.1.7 — Foundation Integration ✅

## Foundation Integration

Version 0.1.7 connects the major foundation components:

- configuration
- structured logging
- EFVP-specific exceptions
- typed financial domain models
- application bootstrap
- integration testing

The application still does not perform live API communication in this
version. External data access begins in Version 0.2.

### v0.1.8 — Foundation Hardening & Validation ✅

## Version 0.2 — Enterprise API Layer

- Generic HTTP service
- JSON service
- FMP API client
- Treasury API client
- Provider abstraction
- Response validation


### v0.2.1 — HTTP Foundation ✅

- Reusable HTTP service
- Simplified HTTP response model
- HTTPS-only request validation
- Request timeout handling
- HTTP transport tests

### v0.2.2 — Central JSON Service ✅

- Central Jackson JSON service
- Shared ObjectMapper configuration
- Java time-module support
- JSON tree parsing
- Typed JSON mapping
- JSON serialization
- JSON service unit tests

### v0.2.3 — FMP API Client ✅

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

### v0.2.4 — Treasury Client ✅

- Dedicated Treasury API client
- Latest 10-year Treasury-rate retrieval
- Treasury JSON validation
- Treasury-to-domain-model mapping
- Treasury client tests
- Manual live Treasury integration test

### v0.2.5 — Provider Layer ✅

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

### v0.2.6 — API Error Handling ✅

- Centralized API error handler
- API authentication exception
- API subscription exception
- API not-found exception
- API rate-limit exception
- API server exception
- API response exception
- HTTP status translation tests

### v0.2.7 — Integration Testing & Testability ✅

- `HttpTransport` network abstraction
- Deterministic test: HTTP transport
- Reusable test: HTTP-response factory
- Mock FMP response tests
- Mock Treasury response tests
- Provider mapping integration tests
- HTTP 402 regression tests
- HTTP 429 regression tests
- HTTP 5xx regression tests
- Malformed JSON regression tests
- Missing provider-field tests
- `FmpApiClient` will depend on `HttpTransport`
- `TreasuryClient` will depend on `HttpTransport`
- JSON parsing failures use `ApiResponseException`
- Automated API tests will no longer require network connectivity

### v0.2.8 — API Integration Release ✅

- Application-level financial-data service
- Application runtime context
- Provider factory and composition boundary
- Complete offline application integration test
- API architecture regression tests
- Centralized provider construction

- Application bootstrap now initializes financial-data dependencies
- Application services depend on `FinancialDataProvider`
- Provider-specific dependencies are isolated from service and valuation layers