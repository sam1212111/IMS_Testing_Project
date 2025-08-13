# End-to-End Testing of Inventory Management System

## Overview
A web-based Inventory Management System was tested to ensure reliable product lifecycle operations including creation, modification, deletion, stock updates, supplier linkage, and reporting.

## Objectives
1. Validate core product CRUD flows.
2. Verify stock threshold alerts.
3. Ensure search, filter, and sort accuracy.
4. Confirm data integrity via API.
5. Establish a repeatable automation regression suite.

## Scope
### In Scope
Login, product CRUD, stock level alerts, search and filters, pagination, supplier association, basic reporting pages, API verification for products.
### Out of Scope
Payment gateways, advanced analytics, role-based access beyond admin and staff, non-English localization, mobile native apps.

## Test Approach
Manual testing for functional and UI flows, automation regression using Selenium with Java and TestNG, and API testing with Postman against Fake Store API. Defect triage followed Jira style fields and priorities.

## Test Levels
Smoke, functional, regression, sanity, UI validation, negative testing, API contract checks.

## Tools
Excel for cases and defect logs, Selenium WebDriver, Java 17, TestNG, Maven, Extent Reports, Postman, Newman, Chrome.

## Entry Criteria
Stable build accessible at https://inventory-management-app.vercel.app/ and Fake Store API available at https://fakestoreapi.com/.
## Exit Criteria
All high and critical defects closed or deferred with sign-off, smoke and regression suite passing, API contract validated, test summary report delivered.

## Environment
Windows 10/11, Chrome latest, Java 17, Maven 3.9+, network access to target endpoints.

## Risks
Unstable demo endpoints, rate limits on public APIs, UI locator changes. Mitigation includes resilient locators, retry logic, and stubs where needed.

## Schedule
Test design: 2 days
Automation: 3 days
API collection: 1 day
Execution and reports: 1 day

## Deliverables
Test plan, test cases, bug report, automation project, Postman collection, final report with screenshots.
