# Selenium Automation Test Suite

A Java-based UI automation test suite built with **Selenium WebDriver** and **TestNG**, used to automate testing of a web-based LIMS (Laboratory Information Management System).

## What it does

This project automates end-to-end browser testing for a LIMS web application, covering the full sample-testing workflow — from login through to result entry and verification. It's organized into reusable utility classes and page/table-specific test classes.

## Project structure

### `GlobalFunction/` — Shared utilities and helpers
- **`Webdriver.java`** – Initializes and configures the Selenium WebDriver (ChromeDriver) instance.
- **`LoginPage.java`** – Reusable login helper for authenticating into the application under test.
- **`Comparing.java`** – Utility for comparing/verifying values on the page (e.g. confirming the logged-in username).
- **`ScannerInput.java`** – Handles console input for interactive test runs.
- **`WebElementList.java`** – Helper for working with lists of web elements.
- **`Testing.java`** – General-purpose test helper functions.
- **`TestFrame.java`** – A Swing-based UI frame, likely used to display or control test data during a run.

### `LIMSDemo/` — LIMS-specific test flows
- **`LIMS.java`** – Main test entry point: logs into the LIMS application and runs through the sample workflow.
- **`Model.java`** – Core workflow logic covering sample registration, pickup, method determination, result entry, and verification.
- **`DisplayTable.java` / `DisplayTable2.java`** – Automates interactions with sample data tables.
- **`GeneralTable.java`, `IncinerationTable.java`, `LandfillTable.java`, `SolidificationTable.java`, `ResultTable.java`, `TestingTable.java`** – Automate testing for different sample/method-specific table types within the LIMS (e.g. general samples, incineration, landfill, solidification).

## Tech stack

- **Language:** Java
- **Test framework:** TestNG
- **Automation:** Selenium WebDriver (ChromeDriver)
- **Barcode/QR support:** ZXing (`com.google.zxing`)
- **UI (for interactive test control):** Java Swing

## Note

Login credentials and environment URLs have been replaced with placeholders (`your-email@example.com`, `your-password`, `https://your-lims-instance.example.com/staging/`) — update `LIMSDemo/LIMS.java` and `LIMSDemo/Model.java` with your own test environment details before running.

This project is shared for portfolio purposes to demonstrate Selenium/TestNG automation experience.
