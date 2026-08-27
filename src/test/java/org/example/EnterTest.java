package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class EnterTest extends BaseTest {

    EnterPage enterPage;
    CommonLocatorsPage commonLocatorsPage;


    @BeforeEach
    void initPage() {
        createUserViaApi();

        enterPage = new EnterPage(driver, wait);
        commonLocatorsPage = new CommonLocatorsPage(driver, wait);
    }

    @AfterEach
    void cleanup() {
        deleteUserViaApi();
    }

    @Test
    @DisplayName("Вход через кнопку «Войти в аккаунт» на главной странице")
    public void checkEnterUsedEnterAccountButton() {
        loginWithApiUser();
        assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }


    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    public void checkEnterUsedPersonalAccountButton() {
        enterPage.clickOnPersonalAccountButton();
        enterPage.fillLoginFields(testEmail, testPassword);
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }

    @Test
    @DisplayName("Вход через кнопку «Регистрация» на главной странице")
    public void checkEnterUsedRegisterButton() {
        commonLocatorsPage.clickEnterAccount();
        commonLocatorsPage.clickRegistrationButtonOnMainPage();
        enterPage.clickOnEnterButtonAfterClickRegisterOrRecovery();
        enterPage.fillLoginFields(testEmail, testPassword);
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }

    @Test
    @DisplayName("Вход через кнопку «Восстановить пароль»")
    public void checkEnterUsedRecoverThePasswordButton() {
        commonLocatorsPage.clickEnterAccount();
        enterPage.clickOnRecoverThePasswordButton();
        enterPage.clickOnEnterButtonAfterClickRegisterOrRecovery();
        enterPage.fillLoginFields(testEmail, testPassword);
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }
}
