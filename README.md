# Automation Exercise Testing Project

A team software testing project for the [Automation Exercise](https://automationexercise.com/) e-commerce practice website.

## Project structure

```text
.
├── README.md
├── Project-Documentation/
├── Manual-Testing/
├── Automation-Testing/
├── API-Testing/
├── Test-Reports/
└── Archive/
    └── Old-Hotel-Booking-System/
```

## Testing areas

- **Manual-Testing/** — one shared location for the team's manual test cases, execution sheets, and bug reports.
- **Automation-Testing/** — one Java, Selenium WebDriver, and TestNG automation project.
- **API-Testing/** — one shared Postman workspace with collections and environments. Only officially documented API endpoints will be tested.
- **Test-Reports/** — consolidated reports for manual, automation, and API execution.
- **Project-Documentation/** — project planning and requirements documents.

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
