package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TabSwitchingTest extends BaseTest {

    PersonalAccountPage personalAccountPage;

    @BeforeEach
    void initPage() {
        personalAccountPage = new PersonalAccountPage(driver, wait);
    }

    @ParameterizedTest
    @CsvSource({"Булки", "Соусы", "Начинки"})
    @DisplayName("Переключение на вкладки")
    void checkTabSwitching(String tabName) {
        personalAccountPage.clickTab(tabName);
        personalAccountPage.waitTabActive(tabName);
        assertTrue(personalAccountPage.isTabActive(tabName),
                "Вкладка '" + tabName + "' не стала активной после клика");
    }
}