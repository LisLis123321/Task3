package org.example;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class RegistrationPage extends BasePage {

    private final CommonLocatorsPage commonLocators;

    public RegistrationPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.commonLocators = new CommonLocatorsPage(driver, wait);
    }

    @FindBy(xpath = ".//label[text() = 'Email']/following-sibling::input")
    private WebElement emailRegisterField;

    @FindBy(xpath = ".//label[text() = 'Пароль']/following-sibling::input")
    private WebElement passwordRegisterField;

    @FindBy(xpath = ".//label[text() = 'Имя']/following-sibling::input")
    private WebElement nameRegisterField;

    @FindBy(xpath = "//button[text() = 'Зарегистрироваться']")
    private WebElement registrationButtonOnRegisterPage;



    @FindBy(xpath = ".//p[text() = 'Некорректный пароль']")
    private WebElement specificValidatorMessage;



    @Step("Переход на страницу входа")
    public void clickOnEnterAccountButton() {
        commonLocators.clickEnterAccount();
    }

    @Step("Переход на страницу регистрации с главной")
    public void clickOnRegisterButtonOnMainPage() {
        commonLocators.clickRegistrationButtonOnMainPage();
    }

    @Step("Заполнение полей регистрации: Имя 'name', Email 'email', Пароль 'password'")
    public void fillFieldsNameEmailPasswordOnRegisterPage(String name, String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailRegisterField));
        nameRegisterField.sendKeys(name);
        emailRegisterField.sendKeys(email);
        passwordRegisterField.sendKeys(password);
    }

    @Step("Клик по кнопке 'Зарегистрироваться'")
    public void clickOnRegisterButtonOnRegisterPage() {
        wait.until(ExpectedConditions.visibilityOf(registrationButtonOnRegisterPage));
        clickOnElement(registrationButtonOnRegisterPage);
    }

    public WebElement waitSpecificValidatorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(specificValidatorMessage));
    }
}
