package org.example;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterPage extends BasePage{

    private final CommonLocatorsPage commonLocators;

    public EnterPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.commonLocators = new CommonLocatorsPage(driver, wait);
    }


    @FindBy(xpath = ".//label[text() = 'Email']/following-sibling::input")
    private WebElement emailLoginField;

    @FindBy(xpath = ".//label[text() = 'Пароль']/following-sibling::input")
    private WebElement passwordLoginField;

    @FindBy(xpath = ".//p[text() = 'Личный Кабинет']")
    private WebElement personalAccountButton;

    @FindBy(xpath = ".//a[text() = 'Войти']")
    private WebElement enterButtonAfterClickRegisterOrRecovery;

    @FindBy(xpath = ".//a[text() = 'Восстановить пароль']")
    private WebElement recoverThePasswordButton;

    @FindBy(xpath = ".//h2[text()='Восстановление пароля']")
    private WebElement recoverThePasswordEpic;



    public WebElement getEnterButtonAfterClickRegister() {
        return enterButtonAfterClickRegisterOrRecovery;
    }
    public WebElement getRecoverThePasswordEpic() {
        return recoverThePasswordEpic;
    }


    @Step("Ввод email и пароля на странице входа")
    public void fillLoginFields() {
        commonLocators.getHeadingEnterOnLoginPage().isEnabled();
        emailLoginField.sendKeys(Credentials.USER.getEmail());
        passwordLoginField.sendKeys(Credentials.USER.getPassword());
    }

    public void fillLoginFields(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(commonLocators.getHeadingEnterOnLoginPage()));
        wait.until(ExpectedConditions.visibilityOf(emailLoginField));
        emailLoginField.sendKeys(email);
        wait.until(ExpectedConditions.visibilityOf(passwordLoginField));
        passwordLoginField.sendKeys(password);
    }

    @Step("Клик по кнопке 'Войти' после перехода из регистрации/восстановления")
    public void clickOnEnterButtonAfterClickRegisterOrRecovery() {
        clickOnElement(enterButtonAfterClickRegisterOrRecovery);
        wait.until(ExpectedConditions.visibilityOf(commonLocators.waitHeadingEnterOnLoginPage()));
    }

    @Step("Клик по кнопке 'Личный Кабинет' в хедере")
    public void clickOnPersonalAccountButton() {
        clickOnElement(personalAccountButton);
        wait.until(ExpectedConditions.visibilityOf(commonLocators.waitHeadingEnterOnLoginPage()));
    }

    @Step("Клик по ссылке 'Восстановить пароль'")
    public void clickOnRecoverThePasswordButton() {
        clickOnElement(recoverThePasswordButton);
        wait.until(ExpectedConditions.visibilityOf(recoverThePasswordEpic));
    }
}
