# Enterprise Financial Valuation Platform

The Enterprise Financial Valuation Platform, or EFVP, is a modular Java
application for professional financial analysis, forecasting, and company
valuation.

The project begins with a Discounted Cash Flow valuation engine and will
incrementally evolve into a broader financial analysis platform.

## Current Version

Version `0.1.2-SNAPSHOT`

## Current Development Phase

Package architecture and responsibility boundaries.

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

```text
src/main/java        Production source code
src/main/resources   Application resources
src/test/java        Automated tests
src/test/resources   Test resources
docs                  Project documentation