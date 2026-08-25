package org.example;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonLocatorsPage extends BasePage {

    private final WebDriverWait wait;

    @FindBy(xpath = ".//button[text() = 'Войти в аккаунт']")
    private WebElement enterAccountButton;

    @FindBy(xpath = "//a[text() = 'Зарегистрироваться']")
    private WebElement registrationButtonOnMainPage;

    @FindBy(xpath = ".//h2[text() = 'Вход']")
    private WebElement headingEnterOnLoginPage;

    @FindBy(xpath = ".//button[text() = 'Оформить заказ']")
    private WebElement placeAnOrderButton;

    @FindBy(xpath = ".//button[text() = 'Войти']")
    private WebElement enterLoginButton;



    public CommonLocatorsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        PageFactory.initElements(driver, this);
        this.wait = wait;
    }


    public WebElement getEnterAccountButton() {
        return enterAccountButton;
    }
    public WebElement getHeadingEnterOnLoginPage() {
        return headingEnterOnLoginPage;
    }
    public WebElement getPlaceAnOrderButton() {
        return placeAnOrderButton;
    }

    @Step("Клик по кнопке 'Войти в аккаунт' и ожидание заголовка 'Вход'")
    public void clickEnterAccount() {
        wait.until(ExpectedConditions.visibilityOf(enterAccountButton));
        enterAccountButton.click();
        wait.until(ExpectedConditions.visibilityOf(headingEnterOnLoginPage));
    }

    @Step("Клик по кнопке 'Зарегистрироваться' на главной странице")
    public void clickRegistrationButtonOnMainPage() {
        wait.until(ExpectedConditions.visibilityOf(registrationButtonOnMainPage));
        registrationButtonOnMainPage.click();
    }

    public WebElement waitHeadingEnterOnLoginPage() {
        return wait.until(ExpectedConditions.visibilityOf(headingEnterOnLoginPage));
    }

    public WebElement waitPlaceAnOrderButtonWhenAuth() {
        return wait.until(ExpectedConditions.visibilityOf(placeAnOrderButton));
    }

    @Step("Клик по кнопке 'Войти' в форме логина")
    public void clickOnEnterLoginButton() {
        clickOnElement(enterLoginButton);
    }
}
