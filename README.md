# Automation Exercise Testing Project

A team software testing project for the [Automation Exercise](https://automationexercise.com/) e-commerce practice website.

## Project structure

The folders are numbered to keep the workflow in the intended order:

```text
.
├── 01-Manual-Testing/
│   └── Bug-Reports/
├── 02-Automation-Testing/
│   └── Execution-Reports/
├── 03-API-Testing/
│   └── Execution-Reports/
├── 04-Project-Documentation/
└── README.md
```

## Testing areas

- **01-Manual-Testing/** — shared manual test cases and bug reports.
- **02-Automation-Testing/** — one shared Java, Selenium WebDriver, and TestNG automation project.
- **03-API-Testing/** — shared Postman collection and environment, using only officially documented endpoints.
- **04-Project-Documentation/** — project planning and requirements documents.

## Team workflow

All six members contribute to the same testing folders. Feature ownership is defined in the Requirements Document; folders are not separated by member.

## Team feature ownership

| Member | Assigned features |
|---|---|
| Member 1 — Abdelhamid Adel | Registration, Existing Email, Valid Login, Invalid Login |
| Member 2 — Hesham Ibrahim | Logout, Update Account, Delete Account, Contact Us |
| Member 3 — Hesham Ahmed | View Products, Product Details, Search Products, Category Products |
| Member 4 — Marwan | Brand Products, Add to Cart, Product Quantity, Remove from Cart |
| Member 5 — Mohamed Sameh | Checkout Registration, Checkout Login, Address Verification, Order Review |
| Member 6 — Ahmed Mostafa | Payment, Order Confirmation, Invoice Download, Subscription |

## Technology

- Manual testing: Excel
- UI automation: Java, Maven, Selenium WebDriver, TestNG
- API testing: Postman
- Version control: Git and GitHub

## API scope

Use only endpoints listed in the official [Automation Exercise API list](https://www.automationexercise.com/api_list). If a feature has no suitable documented endpoint, record API testing as **N/A** rather than inventing an endpoint.

## Current status

Repository structure and planning documents are prepared. Test cases, automation scripts, Postman collections, and execution evidence must be added as the team completes the work.

---

*Repository setup, organization, and version control managed by Abdelhamid Adel.*
