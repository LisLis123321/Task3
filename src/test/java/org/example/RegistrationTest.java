package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationTest extends BaseTest {

    RegistrationPage registration;
    CommonLocatorsPage commonLocatorsPage;

    private String currentTestEmail;
    private String currentTestPassword;

    @BeforeEach
    void initPage() {
        registration = new RegistrationPage(driver, wait);
        commonLocatorsPage = new CommonLocatorsPage(driver, wait);
    }

    @AfterEach
    void cleanupRegisteredUser() {
        if (currentTestEmail != null && currentTestPassword != null) {

            String loginBody = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", currentTestEmail, currentTestPassword);

            var response = given()
                    .baseUri("https://qa-stellarburgers.education-services.ru")
                    .contentType(ContentType.JSON)
                    .body(loginBody)
                    .post("/api/auth/login");

            if (response.statusCode() == 200) {
                this.token = response.path("accessToken").toString();

                given()
                        .baseUri("https://qa-stellarburgers.education-services.ru")
                        .header("Authorization", token)
                        .delete("/api/auth/user")
                        .then()
                        .statusCode(202); // 202 Accepted - ожидаемый статус при успешном удалении
            }
        }

        currentTestEmail = null;
        currentTestPassword = null;
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    public void checkRegistration() {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        String name = "User" + uniqueId;

        currentTestEmail = "user" + uniqueId + "@test.com";
        currentTestPassword = "Password" + uniqueId;

        registration.clickOnEnterAccountButton();
        registration.clickOnRegisterButtonOnMainPage();
        registration.fillFieldsNameEmailPasswordOnRegisterPage(name, currentTestEmail, currentTestPassword);
        registration.clickOnRegisterButtonOnRegisterPage();

        assertTrue(commonLocatorsPage.waitHeadingEnterOnLoginPage().isEnabled());
    }

    @ParameterizedTest
    @CsvFileSource(
            resources = "/PasswordDoc.csv",
            numLinesToSkip = 1,
            delimiter = ','
    )
    @DisplayName("Регистрация с паролем")
    void fillFieldsOfOrderForm(String password, String expectedResult) {
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        String name = "User" + uniqueId;

        // Сохраняем данные. Если регистрация не удастся, @AfterEach это поймет и не будет падать с ошибкой
        currentTestEmail = "user" + uniqueId + "@test.com";
        currentTestPassword = password;

        registration.clickOnEnterAccountButton();
        registration.clickOnRegisterButtonOnMainPage();
        registration.fillFieldsNameEmailPasswordOnRegisterPage(name, currentTestEmail, currentTestPassword);
        registration.clickOnRegisterButtonOnRegisterPage();

        if ("success".equals(expectedResult)) {
            assertTrue(commonLocatorsPage.waitHeadingEnterOnLoginPage().isDisplayed(),
                    "При валидных данных ошибок быть не должно");
        } else {
            assertTrue(registration.waitSpecificValidatorMessage().isEnabled(),
                    "Некорректный пароль");
        }
    }
}