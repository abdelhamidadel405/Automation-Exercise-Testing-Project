# Automation Exercise — Software Testing Project

A six-member Software Testing project focused on testing the public practice e-commerce website [Automation Exercise](https://automationexercise.com/).

> **Project scope:** Manual Testing, UI Automation Testing, and API Testing where an official documented API is available. API endpoints are never assumed or invented.

## Project Objectives
- Verify the main user and shopping workflows against the website's published test scenarios.
- Design traceable positive, negative, and boundary test cases.
- Automate selected UI scenarios using Java, Selenium WebDriver, and TestNG.
- Validate documented API operations using Postman.
- Record execution results, defects, and evidence consistently.

## System Under Test
- Website: https://automationexercise.com/
- Official UI test cases: https://automationexercise.com/test_cases
- Official API documentation: https://automationexercise.com/api_list

## Team Feature Allocation
The team is divided by **website features**. Each member performs Manual Testing and Automation Testing for their assigned features, plus API Testing only when an applicable documented endpoint exists.

| Member | Team Member | Assigned Features |
|---|---|---|
| 1 | Abdelhamid Adel Abdelhamid Abdelrahman | Registration; Existing Email; Valid Login; Invalid Login |
| 2 | Hesham Ibrahim El Sebaei Mohamed | Logout; Update Account; Delete Account; Contact Us |
| 3 | Hesham Ahmed Fathy El Shanawy | View Products; Product Details; Search Products; Category Products |
| 4 | Marwan Mohamed Mohamed Naguib | Brand Products; Add to Cart; Product Quantity; Remove from Cart |
| 5 | Mohamed Sameh El Sayed Mohamed Salam | Checkout Registration; Checkout Login; Address Verification; Order Review |
| 6 | Ahmed Mostafa (أحمد مصطفى) | Payment; Order Confirmation; Invoice Download; Subscription |

## Testing Approach
### Manual Testing
- Test cases are maintained in Excel.
- Each case records its ID, feature, scenario, preconditions, steps, test data, expected result, actual result, execution status, designer, and executor.
- Use unique Test Case IDs across the consolidated team workbook.

### UI Automation
- Language: Java (JDK 17+)
- Browser automation: Selenium WebDriver
- Test framework: TestNG
- Build/dependency management: Apache Maven

### API Testing
- Tool: Postman
- Use only endpoints and request parameters documented by the official API page.
- Features without a documented matching endpoint are marked **API: N/A**; do not create speculative endpoints.

Documented API operations relevant to the project include products list, brands list, product search, login verification, account creation, account deletion, account update, and user details by email. Refer to the official API documentation for current request formats and response codes.

## Repository Structure
```text
Project-Documentation/     Project Planning and Requirements documents
Test-Cases/                Consolidated and member-level manual test cases
Automation-Testing/        Java + Selenium + TestNG automation project
API-Testing/               Postman collections and environments
Bug-Reports/               Defect reports and evidence
Test-Execution-Reports/    Manual and automation execution reports
```

## Getting Started
1. Read the documents in `Project-Documentation/`.
2. Start with the Manual Test Cases assigned to your team member.
3. Execute the matching scenarios on the test website and record actual results.
4. Create API requests only for officially documented API operations.
5. Implement UI automation in the Maven-based Java project.
6. Record defects with clear reproduction steps and evidence.

## Contribution Rules
- Work only on your allocated features unless the team agrees otherwise.
- Keep the same column names and status values across member test-case files.
- Do not overwrite another member's work.
- Use descriptive commit messages and review changes before merging.
- Never commit passwords, access tokens, personal credentials, or browser profile data.

## Project Information
- Project: Automation Exercise Testing Project
- Track: Software Testing
- Team size: 6 members
- Status: In Progress
- Prepared repository documentation by: Abdelhamid Adel

---
This repository is an academic testing project. Automation Exercise is the system under test; this repository is not affiliated with the website.
