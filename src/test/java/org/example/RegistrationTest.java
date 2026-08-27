package org.example;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.util.UUID;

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
            LoginUserRequest loginRequest = new LoginUserRequest(currentTestEmail, currentTestPassword);
            Response loginResponse = userApi.loginUser(loginRequest);
            if (loginResponse.statusCode() == 200) {
                this.token = normalizeToken(loginResponse.path("accessToken"));
                userApi.deleteUser(this.token);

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