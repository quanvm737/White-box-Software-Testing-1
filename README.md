# Discount Service - White-Box Testing Lab

This project is a white-box testing lab designed for the **SWT301/SWT302 (Software Testing)** course. It demonstrates key testing concepts such as branch coverage, mutation testing, and control flow analysis.

## Project Structure

```text
discount-service/
├── pom.xml                          ← JUnit 5 + JaCoCo + PiTest dependencies
├── README.md                        ← This file
├── cfg-tool.html                    ← Open in browser to view Control Flow Graph (CFG)
└── src/
    ├── main/java/com/example/
    │   └── DiscountService.java     ← Production code under test
    └── test/java/com/example/
        └── DiscountServiceTest.java ← Test suite (add your test cases here)
```

---

## Prerequisites

Ensure you have the following installed:

*   **JDK 17+**
*   **Maven 3.9+**
*   **IntelliJ IDEA** (or any preferred Java IDE)

*Note: JUnit 5, JaCoCo, and PiTest dependencies will be automatically resolved and downloaded by Maven on the first run.*

---

## Getting Started

### 1. Run Unit Tests & Generate Branch Coverage (JaCoCo)

To run the tests and generate the JaCoCo coverage report, run:

```bash
mvn test
```

*   **View Report:** Open `target/site/jacoco/index.html` in your web browser.
    *   🟢 **Green**: Lines fully covered by tests.
    *   🟡 **Yellow**: Branches partially covered (missing true or false branch).
    *   🔴 **Red**: Uncovered code.

### 2. Run Mutation Testing (PiTest)

To evaluate the strength of your test cases, run PiTest mutation testing:

```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

*   **View Report:** Open `target/pit-reports/index.html` in your web browser.
    *   🟢 **KILLED**: The test suite successfully detected the injected mutant (Good).
    *   🔴 **SURVIVED**: The mutant was not caught by the tests (Action required: write more assertions/test cases).

### 3. View Control Flow Graph (CFG)

Open `cfg-tool.html` in any web browser to:
*   Visualize the Control Flow Graph (CFG) for the `getDiscount()` method.
*   Interact with paths `P1` through `P5` to see how paths traverse the method.
*   Analyze the Cyclomatic Complexity (CC = 5).

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
