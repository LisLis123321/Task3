
package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonalAccountPageTest extends BaseTest {

    EnterPage enterPage;
    CommonLocatorsPage commonLocatorsPage;
    PersonalAccountPage personalAccountPage;

    @BeforeEach
    void initPage() {
        createUserViaApi(); // создаём пользователя для всех тестов класса
        enterPage = new EnterPage(driver, wait);
        commonLocatorsPage = new CommonLocatorsPage(driver, wait);
        personalAccountPage = new PersonalAccountPage(driver, wait);
    }

    @AfterEach
    void cleanup() {
        deleteUserViaApi();
    }

    @Test
    @DisplayName("Проверка открытия личного кабинета")
    public void checkClickingOnPersonalAccount() {
        loginWithApiUser();
        personalAccountPage.clickOnPersonalAccountButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getTextInPersonalAccount()));
        assertTrue(personalAccountPage.getTextInPersonalAccount().isDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void checkSwitchingFromYourPersonalAccountToTheConstructor() {
        loginWithApiUser();
        personalAccountPage.clickOnCostractorButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getAssembleABurgerSection()));
        assertEquals("Соберите бургер", personalAccountPage.getTextAssembleABurgerSection());
    }

    @Test
    @DisplayName("Выход из аккаунта через личный кабинет")
    public void checkLogOutAccount() {
        loginWithApiUser();
        personalAccountPage.clickOnPersonalAccountButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getTextInPersonalAccount()));
        personalAccountPage.clickOnPersonalAccountButton(); // открываем меню
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getLogOutButton()));
        personalAccountPage.clickOnLogOutButton();
        assertTrue(commonLocatorsPage.waitHeadingEnterOnLoginPage().isEnabled());
    }
}