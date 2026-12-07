# Selenium Test Automation Helpers (Java, Selenium, TestNG)

Java helper classes I wrote for UI test automation of a web-based **LIMS (Laboratory Information Management System)**. They cover browser setup, login, reading values from page elements, editing user settings, and small Swing windows that let a tester pick which test components to run.

This is a portfolio copy. It has no real URLs, accounts or customer data, and the main workflow scripts are not included (see [What is not included](#what-is-not-included)).

## Project structure

```
GlobalFunction/   reusable helpers
  Webdriver.java        starts Chrome (incognito, 30 s implicit wait) or headless Chrome
  LoginPage.java        fills in the login form and submits it
  Comparing.java        reads the signed-in user's company name and email from the top bar and prints them
  MySetting.java        opens the profile settings, sets the email, fills in a missing name or surname, saves, and handles error pop-ups
  WebElementList.java   collects the text of a list of elements into a List<String>
  ScannerInput.java     console input helpers (letter / number prompts)
  TestFrame.java        Swing table "Component Detail" with an editable Result column
  Testing.java          TestNG test that asks for a Sample ID in a small Swing window

LIMSDemo/         Swing windows for choosing what to test
  TestingTable.java, IncinerationTable.java, LandfillTable.java, SolidificationTable.java
                        checkbox tables of user group / component / method / unit for each sample type
  DisplayTable.java     checkbox table of batch ID / sample ID / description / group
config/
  locators.properties.example   XPath keys read by MySetting (copy and fill in)
```

## Tech stack

- Java, Swing (for the selection windows)
- Selenium WebDriver for Java **3.x** (the code uses the Selenium 3 form `new WebDriverWait(driver, seconds)`)
- TestNG
- ChromeDriver (expected at `./drivers/chromedriver.exe`, see `Webdriver.java`)

## Running it

1. Add Selenium 3.x, TestNG and the ChromeDriver to your project.
2. Copy `config/locators.properties.example` to `config/locators.properties` and fill in the XPaths for your own test environment. A different location can be passed with `-Dlocators.file=...`.
3. Pass your own test URL and test account when you call `LoginPage.login(driver, email, password)`. Nothing is stored in this repo.

The classes that use only Java (the Swing windows except `DisplayTable`, plus `ScannerInput` and `TestFrame`) compile with just a JDK.

## What is not included

- The scripts that log in to the real LIMS and run the full sample workflow.
- `LIMSDemo/Model.java`, which reads the batch and sample lists from the LIMS page. `DisplayTable` needs it, so that class will not compile on its own.

They are not part of this public copy.

## Notes

- The hard-coded rows in the Swing tables are generic lab test names, public method standards (ASTM, USEPA, APHA), units and sample limits.
- Passwords are never printed to the console.
