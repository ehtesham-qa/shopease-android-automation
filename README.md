# Shopease Android Automation Framework

*A reusable Android UI automation framework engineered with Java, Appium, TestNG, and Gradle*
*It is designed as a reference architecture for rapid project bootstrap and cross-project*
*scalability.*
*The project incorporates POM-based modular design, data-driven execution, integrated reporting,* *and extensible utility layers with seamless Gradle build and TestNG orchestration support.*

---

##  Project Structure
```
shopease-android-automation/
├── build.gradle                         # Gradle build + dependencies
├── settings.gradle
├── gradle.properties
├── README.md
└── src/
    └── test/
        ├── java/com/shopease/
        │   ├── config/
        │   │   ├── AppConfig.java       # Owner-based typed config interface
        │   │   └── ConfigManager.java   # Config singleton
        │   ├── utils/
        │   │   ├── DriverManager.java   # Appium driver init/teardown (ThreadLocal)
        │   │   ├── WaitUtils.java       # Explicit wait helpers
        │   │   ├── ScreenshotUtils.java # Screenshot capture utility
        │   │   ├── TestDataLoader.java  # JSON test data loader
        │   │   └── ExtentReportManager.java  # ExtentReports singleton
        │   ├── listeners/
        │   │   ├── ExtentReportListener.java  # TestNG → ExtentReports bridge
        │   │   ├── RetryAnalyzer.java   # Retry failed tests (configurable)
        │   │   ├── RetryListener.java   # Applies RetryAnalyzer globally
        │   │   └── ScreenshotListener.java    # Auto-screenshot on failure
        │   ├── pages/                   # Page Object Model (POM)
        │   │   ├── BasePage.java        # Common actions: click, type, scroll
        │   │   ├── LoginPage.java
        │   │   ├── RegisterPage.java
        │   │   ├── ForgotPasswordPage.java
        │   │   ├── HomePage.java
        │   │   ├── SearchPage.java
        │   │   ├── ProductListPage.java
        │   │   ├── ProductDetailPage.java
        │   │   ├── CartPage.java
        │   │   ├── CheckoutPage.java
        │   │   ├── AddressPage.java
        │   │   ├── PaymentPage.java
        │   │   ├── OrderConfirmationPage.java
        │   │   ├── OrderHistoryPage.java
        │   │   ├── OrderDetailPage.java
        │   │   └── ProfilePage.java
        │   └── tests/
        │       ├── BaseTest.java        # @BeforeMethod/@AfterMethod driver lifecycle
        │       ├── auth/
        │       │   ├── LoginTest.java
        │       │   ├── RegisterTest.java
        │       │   └── ForgotPasswordTest.java
        │       ├── checkout/
        │       │   ├── AddToCartTest.java
        │       │   ├── CheckoutFlowTest.java
        │       │   └── PromoCodeTest.java
        │       ├── payment/
        │       │   ├── AddCardTest.java
        │       │   └── PaymentMethodsTest.java
        │       ├── search/
        │       │   └── SearchTest.java
        │       ├── orders/
        │       │   └── OrderHistoryTest.java
        │       └── profile/
        │           └── ProfileUpdateTest.java
        └── resources/
            ├── config/
            │   ├── config.properties    # Appium + device + report config
            │   ├── testng.xml           # Full suite
            │   ├── testng-smoke.xml     # Smoke suite (group: smoke)
            │   └── testng-regression.xml # Regression suite (group: regression)
            ├── testdata/
            │   └── testdata.json        # Users, products, cards, promos, orders
            └── log4j2.xml               # Logging config
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 11 or higher |
| Android Studio / SDK | API 29+ |
| Appium Server | 2.x |
| Node.js | 18+ (for Appium) |
| Gradle | 8.x (wrapper included) |
| IntelliJ IDEA | 2022+ (Community or Ultimate) |

### Install Appium 2 + UiAutomator2 driver
```bash
npm install -g appium
appium driver install uiautomator2
appium                    # starts server on port 4723
```

---

## Running Tests in IntelliJ IDEA

1. **Open project**: `File → Open → select shopease-android-automation folder`
2. IntelliJ will detect `build.gradle` and import automatically.
3. **Configure your device/emulator** in `src/test/resources/config/config.properties`:
   ```properties
   device.name=Pixel_7_Pro
   device.udid=emulator-5554
   platform.version=14
   app.path=/absolute/path/to/shopease-v3.4.1-debug.apk
   ```
4. Start Appium server: `appium`
5. Connect your Android device or launch an AVD.
6. **Run all tests**: right-click `testng.xml` → Run
7. **Run smoke only**: right-click `testng-smoke.xml` → Run

---

## Running via Gradle (Terminal)

```bash
# Full suite
./gradlew test

# Smoke tests only
./gradlew runSmokeTests

# Regression tests only
./gradlew runRegressionTests
```

---

## Reports

After a run, the HTML report is generated at:
```
reports/extent-report.html
```

Open it in any browser. It shows:
- Pass/Fail/Skip per test
- Step-by-step logs for each test
- Screenshot embedded on failure
- System info (device, platform, environment)

Log file is at:
```
reports/shopease-automation.log
```

---

## Test Suites & Groups

| Group | Description | Suite file |
|-------|-------------|------------|
| `smoke` | Critical happy-path tests (~10 tests) | `testng-smoke.xml` |
| `regression` | Full regression coverage (~50 tests) | `testng-regression.xml` |
| *(all)* | Every test | `testng.xml` |

---

## Key Design Decisions

| Pattern | Implementation |
|---------|---------------|
| Page Object Model | Each screen = one Page class extending `BasePage` |
| Fluent API | Page methods return `this` or next page for chaining |
| ThreadLocal driver | Safe parallel execution via `DriverManager` |
| Config management | Type-safe properties via Owner library |
| Test data | Centralised JSON (`testdata.json`) loaded by `TestDataLoader` |
| Reporting | ExtentReports HTML with screenshots attached on failure |
| Retry | Configurable via `retry.count` in `config.properties` |
| Logging | Log4j2 — console + file output |

---

## Test Data (Staging)

| Data | Value |
|------|-------|
| Valid user | `ali.hassan@gmail.com` / `ShopEase@2024` |
| Premium user | `sara.khan@outlook.com` / `Premium@9876` |
| Promo codes | `SAVE20` (20% off), `FLAT500` (Rs.500 off) |
| Test Visa card | `4111 1111 1111 1111` |
| Test Mastercard | `5500 0055 5555 5559` |
| Declined card | `4000 0000 0000 0002` |

---

## Known Issues (tracked)

| ID | Description | Severity |
|----|-------------|----------|
| BUG-101 | `applyPromoCode_invalid` — toast element not found on API 34 | High |
| BUG-102 | `addCard_Visa_3DS` — WebView OTP field not interactable on API 31 | High |
| BUG-103 | `filterByPriceRange_max` — RecyclerView scroll timeout | Medium |
| BUG-104 | `updateAvatar_jpegLarge` — HTTP 413 not shown as friendly error | Medium |
| BUG-105 | `guestCheckout_addressSave` — checkbox state lost on back nav | Low |

---

## Author

**Ehtesham Iqbal, QA Automation Engineer**
Framework Integrations: Appium + ßJava + TestNG + Gradle + ExtentReports
