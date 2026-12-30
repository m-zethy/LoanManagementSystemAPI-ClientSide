# Loan Management System Client (Java Swing)

A desktop application for managing borrowers, loans and payments. It has no database of its own: it gets and saves its data through my [Spring Boot REST API](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot).

## Project Series

1. [Java Swing with file storage](https://github.com/m-zethy/JavaSwingProjectOOP)
2. [Java Swing with MySQL](https://github.com/m-zethy/LoanManagementSystem-IntegratedSQL)
3. [API in pure Java](https://github.com/m-zethy/LoanManagementSystemAPI-PureJava) (unfinished)
4. [REST API with Spring Boot](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot)
5. [**Java Swing client application**](https://github.com/m-zethy/LoanManagementSystemAPI-ClientSide) (you are here)

### What changed from version 2

Version 2 is also a Swing application, but it connects to MySQL directly. Here, the client only sends HTTP requests. The API handles the database, the loan calculations and the payment rules.

## Features

- Register borrowers and view each borrower's profile and loans
- Create loan accounts with simple interest or quarterly compound interest
- Record payments by cash, bank transfer or check
- View a loan's details and payment history
- Search borrowers, loan accounts and payments
- See totals for borrowers, loans, payments and balances on the dashboard
- Check input before sending it, such as age (18 or older), phone number and email format

## Technologies Used

- Java and Java Swing
- Java `HttpClient` for sending requests
- Jackson for converting between JSON and Java objects
- Maven
- `jpackage` for the Windows installer

## Project Architecture

| Package | Responsibility |
|---|---|
| `ui` | Screens, cards and dialogs |
| `service` | Input checks, and the records loaded from the API |
| `http` | Building requests and reading responses |
| `dto` | Objects that match the API's JSON |

`ui` → `service` → `http` → REST API → MySQL

**Design decisions**

- **Requests are sent asynchronously** with `CompletableFuture`, so the window doesn't freeze while waiting for the API.
- **All requests go through one class**, `ApiClient`, so the API address is set in one place.
- **Loaded records are kept in memory by ID**, so searching and opening a record doesn't need another request.
- **Interest and balances come from the API**, so the client doesn't repeat those formulas.

## Screenshots

*All borrower data shown is sample data. Some screens show issues listed under [Known Limitations](#known-limitations).*

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Borrowers
![Borrower list](screenshots/borrowers.png)
![New borrower form](screenshots/new-borrower.png)
![Borrower profile](screenshots/borrower-profile.png)

### Loan Accounts
![Loan accounts](screenshots/loan-accounts.png)
![New loan form](screenshots/new-loan.png)

*The form accepts any rate above 0, but the API only accepts 5% or higher.*

![Loan details](screenshots/loan-details.png)

### Payments
![Payments](screenshots/payments.png)
![New payment form](screenshots/new-payment.png)

## Windows Installer

You can download the `.exe` installer from the [Releases page](https://github.com/m-zethy/LoanManagementSystemAPI-ClientSide/releases).

**The application needs the API to be running.** Without it, the window opens but the lists stay empty and nothing can be saved.

## Running from Source

### Prerequisites

- JDK 11 or later (developed with JDK 26)
- The [Spring Boot API](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot) and its MySQL database
- IntelliJ IDEA, or Maven for running from a terminal

### Setup

Set up and start the API first by following [its README](https://github.com/m-zethy/LoanManagementSystemAPI-SpringBoot#installation-and-setup). Then get the client:

```bash
git clone https://github.com/m-zethy/LoanManagementSystemAPI-ClientSide.git
cd LoanManagementSystemAPI-ClientSide
```

### Configuration

The client connects to `http://localhost:8080`. If your API runs at another address, such as an ngrok link, change `baseUrl` in `src/main/java/com/loanmanagement/client/http/ApiClient.java`.

### How to Run

**IntelliJ IDEA:** open the project folder, wait for Maven to load the dependencies, then run `Main.java`.

**Terminal:**

```bash
mvn compile exec:java "-Dexec.mainClass=com.loanmanagement.client.Main"
```

## What I Learned

The hardest part was packaging the application into an installer. I used `jpackage` with help from ChatGPT, and at this stage I was following instructions more than understanding each step.

Maven was still difficult for me as well. I plan to learn both properly, so I can build an installable program on my own.

What this version puts into practice:

- Separating a client from its server
- Sending `GET` and `POST` requests from Java and reading the JSON responses
- Handling asynchronous results in a Swing interface
- Packaging a Java application for Windows

## Known Limitations

**Errors**

- When the API rejects a request, no message is shown. For example, a payment above the balance or an interest rate below 5% is simply not saved.
- There is also no message when the API can't be reached.
- Leaving the gender blank, or leaving the email blank for more than one borrower, makes the API reject the new borrower.
- The loan form closes after an input error, so the details must be typed again.

**Loans and payments**

- Choosing **Months** or **Weeks** fails, because the `BigDecimal` division has no rounding rule. Only **Years** works.
- After a payment, the dashboard and loan details keep the old balance until the application is restarted.
- The borrower profile shows a loan's total amount under "Outstanding Balance". The loan details screen shows the remaining balance.
- The loan details screen shows the interest rate multiplied by 100, so 5% appears as 500.00.

**Interface**

- "Recent Payment Transactions" on the dashboard is always empty.
- The payment screens show "Total Borrowers: 0" instead of the number of payments.
- The payment dialog is titled "Add Borrower Account" and its button reads "Create Account".
- A borrower's loan count doesn't update after a new loan until the application is restarted.
- Records can be created and viewed, but not edited or deleted.

**Project setup**

- The API address is written in the source code, so changing it means rebuilding the application.
- `pom.xml` includes Kotlin settings that were added by mistake. The project has no Kotlin code.

## Future Improvements

- Fix the limitations above
- Improve the business logic
- Add new features for the loan process
