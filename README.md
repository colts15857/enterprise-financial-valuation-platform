# Enterprise Financial Valuation Platform

The Enterprise Financial Valuation Platform, or EFVP, is a modular Java
application for professional financial analysis, forecasting, and company
valuation.

The project begins with a Discounted Cash Flow valuation engine and will
incrementally evolve into a broader financial analysis platform.

## Current Version

Version `0.1.3-SNAPSHOT`

## Current Development Phase

Centralized application and DCF configuration.

## Configuration

EFVP uses centralized configuration objects.

### Financial Modeling Prep

The FMP API key is read from:

`FMP_API_KEY`

The API key is never stored in source code.

### DCF Assumptions

Default valuation assumptions currently include:

- Fallback risk-free rate: 4.687%
- Expected market return: 10.00%
- Terminal growth rate: 2.50%
- Stage-one period: 5 years
- Total forecast period: 10 years

### Treasury Data

Treasury-rate retrieval is configured independently so the
data provider can be replaced in future versions without
changing valuation logic.





## Package Architecture

| Package | Responsibility |
|---|---|
| `app` | Application startup and user-interface entry points |
| `api` | Low-level HTTP and external API communication |
| `cache` | Disk and memory caching |
| `config` | Application and financial configuration |
| `exception` | Typed application exceptions |
| `math` | Financial and mathematical calculations |
| `model` | Financial and valuation domain models |
| `provider` | Financial data-provider abstractions |
| `report` | Report generation and exports |
| `service` | Application workflow coordination |
| `util` | General-purpose utilities |
| `valuation` | Valuation models and strategies |

## Planned Capabilities

- Company financial data retrieval
- Historical financial analysis
- Free cash flow forecasting
- Cost of capital calculations
- Multi-stage DCF valuation
- Reverse DCF analysis
- Sensitivity analysis
- Comparable company analysis
- Portfolio tracking
- PDF and spreadsheet reporting
- JavaFX desktop interface

## Technology Stack

- Java 17
- Maven
- JUnit 5
- Jackson
- Java HttpClient
- BigDecimal
- SLF4J and Logback
- JavaFX

## Project Structure

src/main/java        Production source code
src/main/resources   Application resources
src/test/java        Automated tests
src/test/resources   Test resources
docs                  Project documentation