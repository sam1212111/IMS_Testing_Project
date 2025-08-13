# Test Plan: Inventory Management System
## Objective
Validate core inventory flows including authentication, product CRUD, and stock alerts across UI and API.

## Scope
In scope: Authentication, Product management, Search, Stock thresholds, API CRUD for products. Out of scope: Payments, Third-party integrations.

## Test Approach
Manual functional and UI testing, Selenium automation for regression, Postman for API. Exploratory passes for usability and cross-browser on Chrome and Chromium-based browsers.

## Entry Criteria
Stable build accessible at https://inventory-management-app.vercel.app/ and API reachable at https://fakestoreapi.com.

## Exit Criteria
Zero open critical defects, 95% pass rate on high-priority cases, green automation suite on two consecutive runs.

## Deliverables
Test cases, bug report, automation suite, API collection, execution report.

## Risks and Mitigation
Public demo instability mitigated by retries and test data reset; locator brittleness mitigated via page objects.

## Schedule
Design, authoring, execution, automation, and reporting phases completed within two weeks.

## Team and Tools
Solo execution using Jira format, Excel, Selenium WebDriver, Java, TestNG, Maven, Extent Reports, Postman, Newman.
