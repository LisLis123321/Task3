package org.example;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;

public class BaseTest {

    protected WebDriver driver;
    protected Actions actions;
    protected WebDriverWait wait;

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";
    private static final String BASE_API_URL = "https://qa-stellarburgers.education-services.ru";

    protected String testEmail;
    protected String testPassword;
    protected String testName;
    protected String token;

    protected UserAPI userApi;


    @BeforeEach
    void setup() {
        RestAssured.baseURI = BASE_API_URL;
        userApi = new UserAPI();

        String browser = System.getProperty("browser", "chrome");
        driver = createDriver(browser);
        driver.manage().window().maximize();

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        actions = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(7));

        String baseUrl = System.getProperty("baseUrl", BASE_URL);
        driver.get(baseUrl);
    }

    private WebDriver createDriver(String browser) {
        if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions ffOptions = new FirefoxOptions();
            ffOptions.setPageLoadStrategy(PageLoadStrategy.EAGER);
            return new FirefoxDriver(ffOptions);
        }

        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

        return new ChromeDriver(options);
    }

    @Step("Создание тестового пользователя через API")
    protected void createUserViaApi() {
        testEmail = "autotest-" + UUID.randomUUID().toString().substring(0, 8) + "@yandex.ru";
        testPassword = "password123";
        testName = "User_" + UUID.randomUUID().toString().substring(0, 5);

        RegisterUserRequest registerRequest = new RegisterUserRequest(testEmail, testPassword, testName);
        Response response = userApi.registerUser(registerRequest);
        response.then().statusCode(200);
        this.token = normalizeToken(response.path("accessToken"));
        if (this.token != null) {
            this.token = this.token.replace("\"", "").trim();
            if (this.token.startsWith("Bearer ")) {
                this.token = this.token.substring(7);
            }
        }
    }

    @Step("Удаление тестового пользователя через API")
    protected void deleteUserViaApi() {
        if (this.token != null) {
            System.out.println("Токен для удаления: " + this.token);
            userApi.deleteUser(this.token);
        }
    }

    @Step("Логин пользователя через UI с использованием API-данных")
    protected void loginWithApiUser() {
        CommonLocatorsPage commonLocatorsPage = new CommonLocatorsPage(driver, wait);
        EnterPage enterPage = new EnterPage(driver, wait);

        commonLocatorsPage.clickEnterAccount();
        enterPage.fillLoginFields(testEmail, testPassword);
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
    }

    protected String normalizeToken(String token) {
        if (token == null) return null;
        token = token.replace("\"", "").trim();
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return token;
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
