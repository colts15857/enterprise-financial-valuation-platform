# Enterprise Financial Valuation Platform

The **Enterprise Financial Valuation Platform (EFVP)** is a modular Java
application for financial analysis, forecasting, and professional company
valuation.

The project began as a working Discounted Cash Flow (DCF) prototype and is
being rebuilt into a maintainable, testable, and extensible financial
valuation platform using professional software engineering practices.

The initial focus is a multi-stage Discounted Cash Flow valuation engine.
Future versions will expand the platform to support additional valuation
models, financial analysis tools, portfolio functionality, reporting, and a
desktop graphical interface.

------------------------------------------------------------------------------------

## Current Version

Version `0.2.8-SNAPSHOT`

## Current Development Phase

**API Integration Release**

## Application API Integration

EFVP composes external financial-data infrastructure during application
bootstrap.

Application services depend on the `FinancialDataProvider` abstraction
rather than provider-specific API clients.

The production dependency chain is:

`FinancialDataService`
→ `FinancialDataProvider`
→ `FmpProvider`
→ `FmpApiClient` / `TreasuryClient`
→ `HttpTransport`

`ProviderFactory` centralizes construction of provider-specific
dependencies.

Automated integration tests exercise the complete application data
pipeline using deterministic HTTP responses and do not require internet
access or API credentials.


## Network Testability

EFVP isolates network transport behind the `HttpTransport` interface.

Production requests use:

`HttpService`

Automated tests use deterministic in-memory HTTP responses.

This allows API clients and provider mappings to be tested without:

- external internet access
- API credentials
- provider rate limits
- subscription availability
- remote service uptime

Live API smoke tests remain available separately and are disabled during
normal automated builds.


### Scenario Testing `v0.2.7`

```Valid FMP profile```	            ✅
```Ticker normalization```          ✅
`Valid Treasury rate`	            ✅
`Treasury percentage conversion`    ✅
_______________________________________
`FMP   →   CompanyProfile`          ✅
`FMP   →   EnterpriseValue`         ✅
`FMP   →   CashFlowStatement`       ✅
_______________________________________

`Negative net debt`	            ✅
`Free cash flow`                    ✅
`Malformed JSON`	            ✅
`Missing JSON fields`	            ✅
`Invalid Treasury date`	            ✅
`HTTP 402`	                    ✅
`HTTP 429`	                    ✅
`HTTP 500`	                    ✅
`HTTP 503`	                    ✅
`Empty FMP response`	            ✅
`No external network during build`  ✅





## API Error Handling

EFVP translates HTTP failures into typed application exceptions.

Current API exceptions include:

- `ApiAuthenticationException`
- `ApiSubscriptionException`
- `ApiNotFoundException`
- `ApiRateLimitException`
- `ApiServerException`
- `ApiResponseException`

HTTP transport failures are distinguished from malformed provider data.

This allows application services and future user interfaces to provide
clearer error messages without depending directly on HTTP status codes.

## Financial Data Providers

EFVP isolates external data providers behind the
`FinancialDataProvider` interface.

The current implementation is:

`FmpProvider`

The provider layer is responsible for converting external provider data
into EFVP domain models.

Application and valuation services do not depend directly on Financial
Modeling Prep.

This allows additional data providers to be introduced in future versions
without rewriting valuation logic.

## Treasury Integration

EFVP isolates Treasury-rate retrieval through `TreasuryClient`.

The current implementation retrieves Treasury data through Financial
Modeling Prep while keeping the Treasury responsibility separate from
company-data retrieval.

The client currently provides the latest 10-year Treasury yield and maps
the provider response into the `TreasuryRate` domain model.

Treasury yields are stored internally as decimal rates.

For example:

`4.687%` becomes `0.04687`.

## Financial Modeling Prep Integration

EFVP accesses Financial Modeling Prep through `FmpApiClient`.

Current supported endpoints include:

- Company Profile
- Enterprise Values
- Cash Flow Statements
- Income Statements
- Balance Sheet Statements

`FmpApiClient` is responsible for FMP-specific request construction
and basic response validation.

The API key is never written to application logs.

Automated unit tests do not make live external API requests.


## JSON Architecture

EFVP uses Jackson for JSON serialization and deserialization.

All Jackson configuration is centralized in `JsonService`.

Responsibilities include:

- parsing raw JSON
- mapping JSON to typed Java objects
- serializing Java objects
- supporting Java date/time types
- translating JSON parsing failures into EFVP exceptions

Other application classes should not create their own `ObjectMapper`
instances.


## Validation

EFVP centralizes common validation and normalization logic.

Current utilities include:

- `ValidationUtils`
- `TickerUtils`

These utilities prevent duplicated validation rules across domain models
and services.

Ticker symbols are normalized before entering the financial-data and
valuation layers.

**Foundation Integration**

Version 0.1.7 connects the major foundation components:

- configuration
- structured logging
- EFVP-specific exceptions
- typed financial domain models
- application bootstrap
- integration testing


## Domain Models

EFVP represents financial information using strongly typed domain models
rather than passing raw JSON throughout the application.

Current models include:

- `CompanyProfile`
- `EnterpriseValue`
- `CashFlowStatement`
- `BalanceSheet`
- `IncomeStatement`
- `TreasuryRate`
- `DcfInput`
- `DcfResult`

Currency and share quantities use `BigDecimal`.

This allows API-specific JSON structures to remain isolated from the
valuation engine.


## Exception Handling

EFVP uses a dedicated application exception hierarchy.

```text
EfvpException
  |-- ApiException
  |-- ConfigurationException
  |-- CacheException
  |-- ValidationException
  |-- ValuationException

Version 0.1.4 introduces centralized application logging using SLF4J and
Logback.

```

## Project Goals

EFVP is being designed to:

- Retrieve company financial data automatically
- Retrieve market and Treasury data
- Analyze historical financial performance
- Calculate Free Cash Flow
- Calculate the cost of equity and WACC
- Generate multi-stage financial forecasts
- Perform Discounted Cash Flow valuation
- Calculate Enterprise Value
- Perform the Enterprise Value to Equity Value bridge
- Calculate intrinsic value per share
- Calculate margin of safety
- Support sensitivity analysis
- Support reverse DCF analysis
- Support additional valuation models
- Generate professional financial reports
- Provide portfolio analysis capabilities
- Eventually provide a JavaFX desktop interface

---

## Technology Stack

The current and planned technology stack includes:

- Java 17 compatibility target
- Maven
- JUnit 5
- SLF4J
- Logback
- Jackson ObjectMapper
- Java Native HttpClient
- BigDecimal for monetary and share calculations
- Financial Modeling Prep API
- JavaFX
- Git
- GitHub

Development is currently performed using Apache NetBeans.

The project may be built using a newer JDK while Maven targets Java 17
compatibility.

---

## Current Architecture

EFVP uses a layered package architecture.

```text
com.portfolio.efvp
│
├── app
├── api
├── cache
├── config
├── exception
├── math
├── model
├── provider
├── report
├── service
├── util
└── valuation
```

### Package Responsibilities

| Package | Responsibility |
|---|---|
| `app` | Application startup and future user-interface entry points |
| `api` | Low-level HTTP and external API communication |
| `cache` | Caching infrastructure and cache management |
| `config` | Application, API, Treasury, and valuation configuration |
| `exception` | EFVP-specific exception hierarchy |
| `math` | Reusable financial and mathematical calculations |
| `model` | Financial and valuation domain models |
| `provider` | Abstractions for external financial-data providers |
| `report` | Report generation and export functionality |
| `service` | Application workflow and business-service coordination |
| `util` | General-purpose utilities |
| `valuation` | Valuation engines, models, and strategies |

---

## Project Structure

```text
enterprise-financial-valuation-platform/
│
├── docs/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/portfolio/efvp/
│   │   │
│   │   └── resources/
│   │       └── logback.xml
│   │
│   └── test/
│       ├── java/
│       │   └── com/portfolio/efvp/
│       │
│       └── resources/
│
├── .gitignore
├── CHANGELOG.md
├── CONTRIBUTING.md
├── LICENSE
├── pom.xml
├── README.md
└── ROADMAP.md
```

The Maven-generated `target/` directory may also exist locally but is
excluded from source control.

---

## Configuration

EFVP uses centralized configuration rather than embedding application
settings directly inside business logic.

The current configuration architecture includes:

```text
ApplicationConfig
│
├── FmpConfig
├── TreasuryConfig
└── DcfConfig
```

### ApplicationConfig

`ApplicationConfig` acts as the root configuration object and provides
access to the application's individual configuration components.

### FmpConfig

`FmpConfig` manages configuration related to Financial Modeling Prep,
including:

- FMP base URL
- API credentials
- HTTP request timeout

### TreasuryConfig

`TreasuryConfig` isolates Treasury-rate retrieval settings from the rest of
the application.

This separation allows the Treasury data provider to be replaced later
without requiring changes to the DCF engine.

### DcfConfig

`DcfConfig` centralizes the default financial assumptions used by the
valuation system.

Current defaults include:

| Assumption | Default |
|---|---:|
| Fallback Risk-Free Rate | 4.687% |
| Expected Market Return | 10.00% |
| Terminal Growth Rate | 2.50% |
| Stage-One Forecast Period | 5 years |
| Total Explicit Forecast Period | 10 years |

These are application defaults and may be made configurable by individual
valuation scenarios in future versions.

---

## API Key Configuration

EFVP does **not** store the Financial Modeling Prep API key in source code.

The application reads the key from the following environment variable:

```text
FMP_API_KEY
```

For local testing, a Java system property may also be used:

```text
-Dfmp.api.key=YOUR_KEY
```

Additional supported configuration properties may include:

```text
-Dfmp.base.url=...
-Dfmp.timeout.seconds=...
```

### Security Rule

Never commit:

- API keys
- passwords
- access tokens
- credentials
- `.env` files
- local secret configuration files

Sensitive configuration must remain outside the Git repository.

---

## Logging

EFVP uses **SLF4J** as its logging API and **Logback** as the current logging
implementation.

Logging configuration is located at:

```text
src/main/resources/logback.xml
```

Application code should use structured logging rather than direct console
output.

Example:

```java
private static final Logger LOGGER =
        LoggerFactory.getLogger(MyClass.class);

LOGGER.info("Application started.");
LOGGER.debug("Processing ticker: {}", ticker);
LOGGER.warn("Cached Treasury rate is stale.");
LOGGER.error("Unable to retrieve financial data.", exception);
```

### Logging Levels

EFVP uses the standard logging levels:

- `TRACE` — extremely detailed diagnostic information
- `DEBUG` — development and troubleshooting information
- `INFO` — normal application lifecycle information
- `WARN` — recoverable or potentially problematic conditions
- `ERROR` — failures requiring attention

Sensitive information such as API keys must **never** be written to logs.

---

## Financial Architecture

The valuation system is being designed so that financial calculations do
not directly depend on external APIs.

The intended flow is:

```text
External Financial APIs
        │
        ▼
API Layer
        │
        ▼
Provider Layer
        │
        ▼
Cache Layer
        │
        ▼
Domain Models
        │
        ▼
Service Layer
        │
        ▼
Valuation Engine
        │
        ▼
Valuation Result
        │
        ▼
Reporting / UI
```

This prevents the DCF engine from needing to know how financial data was
downloaded, cached, or stored.

---

## DCF Methodology

The original EFVP prototype uses a multi-stage Discounted Cash Flow model.

The planned production engine will include:

### Stage 1

High-growth forecast period.

Default:

```text
Years 1–5
```

The user will eventually be able to provide or derive an initial projected
growth rate.

### Stage 2

Growth-transition period.

Default:

```text
Years 6–10
```

Growth gradually transitions toward the long-run terminal growth rate.

### Terminal Value

Terminal value uses the Gordon Growth Model:

```text
Terminal Value =
FCF × (1 + g)
──────────────
   WACC - g
```

where:

- `FCF` = Free Cash Flow
- `g` = Terminal Growth Rate
- `WACC` = Weighted Average Cost of Capital

### Equity Bridge

The valuation process will convert Enterprise Value into Equity Value:

```text
Equity Value = Enterprise Value - Net Debt
```

where:

```text
Net Debt = Total Debt - Cash
```

A company with more cash than debt can therefore have **negative net debt**.

Intrinsic value per share is then calculated as:

```text
Intrinsic Value Per Share =
Equity Value
────────────
Shares Outstanding
```

---

## Numerical Precision

Financial calculations involving currency and share quantities are planned
to use `BigDecimal` rather than binary floating-point arithmetic.

This is intended to prevent avoidable precision errors in:

- Free Cash Flow
- Enterprise Value
- Equity Value
- Debt
- Cash
- Terminal Value
- Present Value
- Shares Outstanding
- Intrinsic Value

Some configuration percentages currently use `double` while the foundation
architecture is being developed. Financial-calculation precision will be
strengthened as the valuation engine is implemented.

---

## Testing

EFVP uses **JUnit 5**.

Current tests cover areas including:

- Application startup
- Package architecture
- Configuration loading
- Configuration validation
- DCF default assumptions
- FMP configuration
- Treasury configuration
- Logging initialization

Tests are located under:

```text
src/test/java
```

Production code is located under:

```text
src/main/java
```

---

## Building the Project

From the project root, Maven can build and test the application with:

```bash
mvn clean test
```

When using Apache NetBeans with bundled Maven:

```text
Right-click project
→ Clean and Build
```

A successful build should end with:

```text
BUILD SUCCESS
```

---

## Development Roadmap

### Version 0.1 — Foundation

#### v0.1.1 — Project Initialization ✅

- Maven project structure
- Java 17 configuration
- JUnit 5
- Repository documentation
- Base application entry point
- Git-ready structure

#### v0.1.2 — Package Architecture ✅

- Layered package architecture
- Package responsibility boundaries
- Application package organization
- Architecture validation

#### v0.1.3 — Configuration System ✅

- `ApplicationConfig`
- `FmpConfig`
- `TreasuryConfig`
- `DcfConfig`
- Environment-variable API credentials
- Configuration validation
- Configuration tests

#### v0.1.4 — Logging 🚧

- SLF4J
- Logback
- Centralized logging configuration
- Structured application logging
- Logging initialization tests
- Removal of unnecessary direct console output

#### v0.1.5 — Exception Hierarchy

Planned exceptions include:

- `EfvpException`
- `ApiException`
- `ConfigurationException`
- `CacheException`
- `ValidationException`
- `ValuationException`

#### v0.1.6 — Core Domain Models

Planned models include:

- `CompanyProfile`
- `EnterpriseValue`
- `CashFlowStatement`
- `BalanceSheet`
- `IncomeStatement`
- `TreasuryRate`
- `DcfInput`
- `DcfResult`

#### v0.1.7 — Foundation Integration

- Application bootstrap
- Configuration integration
- Logging integration
- Exception integration
- Domain-model integration
- Foundation test suite

---

### Version 0.2 — Enterprise API Layer

Version 0.2 will begin integrating live financial data.

Planned work includes:

- Java `HttpClient` abstraction
- Jackson JSON processing
- FMP API client
- Treasury-rate retrieval
- Provider abstraction
- HTTP response validation
- Timeout handling
- Authentication handling
- Subscription/access error handling
- Rate-limit handling
- API integration tests

HTTP failures will eventually be distinguished rather than treated as
generic connection failures.

Examples include:

```text
401 / 403 → Authentication or authorization problem
402       → Subscription or endpoint-access problem
404       → Resource or symbol unavailable
429       → API rate limit
5xx       → Remote service failure
```

---

## Future Capabilities

Future EFVP versions are planned to include:

- Historical financial-statement analysis
- Free Cash Flow normalization
- CAPM calculations
- WACC calculations
- Multi-stage forecasting
- Gordon Growth terminal valuation
- Reverse DCF
- Sensitivity tables
- Comparable-company analysis
- Scenario analysis
- Disk and memory caching
- Cache expiration policies
- Portfolio valuation
- PDF reporting
- Spreadsheet exports
- JavaFX desktop dashboard
- Additional financial-data providers

---

## Git Workflow

Development follows a versioned Git workflow.

Typical development cycle:

```text
Implement feature
      ↓
Run tests
      ↓
Clean and Build
      ↓
Review changes
      ↓
Commit
      ↓
Push to GitHub
      ↓
Tag completed milestone
```

Example commit messages:

```text
build: configure Maven project
docs: update project documentation
feat: add FMP configuration
feat: add structured logging
fix: handle invalid configuration
test: add configuration validation tests
refactor: separate provider responsibilities
```

---

## Documentation

Additional architecture and development documentation is stored in:

```text
docs/
```

The repository also contains:

- `CHANGELOG.md` — notable project changes
- `ROADMAP.md` — planned versions and milestones
- `CONTRIBUTING.md` — development and contribution standards

---

## Project Status

EFVP is currently under active development.

The current milestone is:

**Version 0.1.4 — Structured Logging**

The next planned milestone is:

**Version 0.1.5 — Exception Hierarchy**