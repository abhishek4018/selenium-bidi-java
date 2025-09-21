# Selenium BiDi Java Project

A modern Selenium automation project utilizing the new BiDi (Bidirectional) protocol for advanced browser automation capabilities, implemented in Java with Maven and TestNG.

## 🎉 Project Status

✅ **Fully Functional** - All core features working  
✅ **Java 11+** - Compatible and tested  
✅ **Maven Dependencies** - Selenium 4.15.0, TestNG, WebDriverManager  
✅ **Tests Ready** - Complete test framework setup  
✅ **Ready for Production** - Professional project structure  

### Quick Verification
```bash
# Compile and run tests
mvn clean test

# Run specific test class
mvn test -Dtest=MinimalTest

# Run with specific browser
mvn test -Pfirefox
```

## Features

- **BiDi Protocol Support**: Advanced browser control using Selenium's BiDi features
- **Console Log Monitoring**: Capture and analyze browser console logs
- **Network Request Monitoring**: Track network requests and responses
- **Screenshot Capture**: Advanced screenshot capabilities using BiDi
- **Event Subscription**: Subscribe to various browser events
- **Page Object Model**: Clean, maintainable test structure
- **Parallel Testing**: Run tests in parallel for faster execution
- **Comprehensive Reporting**: Allure and ExtentReports integration
- **Cross-Browser Support**: Chrome, Firefox, Edge

## Project Structure

```
selenium-bidi-java/
├── src/main/java/com/seleniumbidi/
│   ├── config/
│   │   └── TestConfig.java          # Configuration settings
│   ├── pages/
│   │   ├── BasePage.java           # Base page class
│   │   └── HomePage.java           # Home page object model
│   └── utils/
│       ├── DriverManager.java      # Driver management utilities
│       └── BiDiManager.java        # BiDi management utilities
├── src/test/java/com/seleniumbidi/tests/
│   ├── BaseTest.java               # Base test class
│   ├── BiDiFeaturesTest.java       # BiDi feature tests
│   └── MinimalTest.java            # Basic functionality tests
├── src/test/resources/
│   ├── log4j2.xml                  # Logging configuration
│   └── allure.properties           # Allure configuration
├── target/                         # Build output directory
├── pom.xml                         # Maven configuration
├── testng.xml                      # TestNG configuration
└── README.md                       # This file
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome, Firefox, or Edge browser
- Internet connection (for downloading drivers)

## Installation

1. Clone or download this project
2. Navigate to the project directory:
   ```bash
   cd selenium-bidi-java
   ```

3. Install dependencies:
   ```bash
   mvn clean install
   ```

## Usage

### Basic Test Execution

Run all tests:
```bash
mvn test
```

Run tests with specific browser:
```bash
mvn test -Pchrome
mvn test -Pfirefox
mvn test -Pedge
```

Run tests in headless mode:
```bash
mvn test -Pheadless
```

### Running Specific Test Categories

Run smoke tests:
```bash
mvn test -Dgroups=smoke
```

Run regression tests:
```bash
mvn test -Dgroups=regression
```

Run BiDi-specific tests:
```bash
mvn test -Dgroups=bidi
```

### Running Specific Test Classes

Run minimal tests:
```bash
mvn test -Dtest=MinimalTest
```

Run BiDi features tests:
```bash
mvn test -Dtest=BiDiFeaturesTest
```

### Parallel Execution

Run tests in parallel:
```bash
mvn test -Dparallel=methods -DthreadCount=4
```

### Generate Reports

Generate Allure report:
```bash
mvn allure:report
```

View Allure report:
```bash
mvn allure:serve
```

## BiDi Features Demonstrated

### 1. Console Log Monitoring
```java
// Subscribe to console events and capture logs
List<LogEntry> logs = BiDiManager.getConsoleLogs();
```

### 2. Network Request Monitoring
```java
// Monitor network requests and responses
List<RequestData> networkLogs = BiDiManager.getNetworkLogs();
```

### 3. Advanced Screenshot Capture
```java
// Capture screenshots using BiDi
CompletableFuture<byte[]> screenshot = BiDiManager.captureScreenshot();
```

### 4. Event Subscription
```java
// Subscribe to various browser events
BiDiManager.subscribeToEvents(Arrays.asList(
    "browsingContext.domContentLoaded",
    "network.beforeRequestSent",
    "log.entryAdded"
));
```

### 5. BiDi Navigation
```java
// Navigate using BiDi
CompletableFuture<NavigationResult> result = BiDiManager.navigateTo("https://example.com");
```

## Configuration

Edit `src/main/java/com/seleniumbidi/config/TestConfig.java` to customize:

- Browser selection (Chrome, Firefox, Edge)
- Headless mode
- Window size
- Timeouts
- BiDi event subscriptions
- Test data

## Maven Profiles

The project includes several Maven profiles:

- **chrome** (default): Run tests with Chrome browser
- **firefox**: Run tests with Firefox browser
- **edge**: Run tests with Edge browser
- **headless**: Run tests in headless mode

## Reports

Test reports are generated in the `target/` directory:

- **Allure Results**: `target/allure-results/` - Allure-compatible results
- **Test Reports**: `target/surefire-reports/` - TestNG reports
- **Logs**: `target/logs/` - Application logs
- **Screenshots**: `target/screenshots/` - Screenshots on test failures

## Environment Variables

You can set these system properties to customize test execution:

```bash
# Browser selection
mvn test -Dbrowser=firefox

# Headless mode
mvn test -Dheadless=true

# Log level
mvn test -Dlog.level=DEBUG
```

## Troubleshooting

### Common Issues

1. **WebDriver not found**: WebDriverManager will automatically download the appropriate driver
2. **BiDi not supported**: Make sure you're using Selenium 4.15+ and a compatible browser
3. **Permission errors**: Ensure the target directory is writable
4. **Java version**: Ensure you're using Java 11 or higher

### Debug Mode

Run tests with debug logging:
```bash
mvn test -Dlog.level=DEBUG
```

## Contributing

1. Follow the existing code structure
2. Add appropriate test groups and descriptions
3. Update documentation as needed
4. Ensure all tests pass before submitting

## License

This project is open source and available under the MIT License.

## Comparison with Python Version

| Feature | Python Version | Java Version |
|---------|---------------|--------------|
| Framework | pytest | TestNG |
| Package Manager | pip | Maven |
| BiDi Support | ✅ | ✅ |
| Page Object Model | ✅ | ✅ |
| Parallel Execution | ✅ | ✅ |
| Reporting | HTML + Allure | Allure + ExtentReports |
| Logging | Built-in | Log4j2 |
| Type Safety | Dynamic | Static |
