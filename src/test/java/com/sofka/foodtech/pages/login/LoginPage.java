package com.sofka.foodtech.pages.login;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.pages.base.BasePage;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    @FindBy(id = "email")
    private WebElement identifierInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "rememberMe")
    private WebElement rememberMeCheckbox;

    @FindBy(xpath = "//button[normalize-space()='Iniciar sesión']")
    private WebElement signInButton;

    @FindBy(xpath = "//*[normalize-space()='Credenciales inválidas']")
    private WebElement invalidCredentialsMessage;

    public LoginPage(WebDriver driver, EnvironmentConfig environmentConfig) {
        super(driver, environmentConfig);
    }

    public void open() {
        openRelativePath(environmentConfig.loginPath());
        waits.untilVisible(identifierInput);
        waits.untilVisible(passwordInput);
        waits.untilClickable(signInButton);
    }

    public void signIn(String identifier, String password, boolean rememberMe) {
        waits.untilVisible(identifierInput).clear();
        identifierInput.sendKeys(identifier);

        waits.untilVisible(passwordInput).clear();
        passwordInput.sendKeys(password);

        if (rememberMeCheckbox.isSelected() != rememberMe) {
            waits.untilClickable(rememberMeCheckbox).click();
        }

        waits.untilClickable(signInButton).click();
    }

    public boolean isInvalidCredentialsMessageVisible() {
        try {
            return waits.untilVisible(invalidCredentialsMessage).isDisplayed();
        } catch (TimeoutException exception) {
            return false;
        }
    }
}
