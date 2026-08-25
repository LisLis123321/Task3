package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


class PersonalAccountPageTest extends BaseTest {

    EnterPage enterPage;
    CommonLocatorsPage commonLocatorsPage;
    PersonalAccountPage personalAccountPage;


    @BeforeEach
    void initPage() {
        createUserViaApi();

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
        personalAccountPage.clickOnPersonalAccountButton(); // Открываем выпадающее меню
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getLogOutButton()));
        personalAccountPage.clickOnLogOutButton();
        assertTrue(commonLocatorsPage.waitHeadingEnterOnLoginPage().isEnabled());
    }

    @ParameterizedTest
    @CsvSource({"Булки", "Соусы", "Начинки"})
    @DisplayName("Переключение на вкладки")
    void checkTabSwitching(String tabName) {
        loginWithApiUser();

        personalAccountPage.clickTab(tabName);
        personalAccountPage.waitTabActive(tabName);

        assertTrue(personalAccountPage.isTabActive(tabName),
                "Вкладка '" + tabName + "' не стала активной после клика");
    }
}