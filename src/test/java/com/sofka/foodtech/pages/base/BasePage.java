package com.sofka.foodtech.pages.base;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.utils.WaitStrategies;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final EnvironmentConfig environmentConfig;
    protected final WaitStrategies waits;

    protected BasePage(WebDriver driver, EnvironmentConfig environmentConfig) {
        this.driver = driver;
        this.environmentConfig = environmentConfig;
        this.waits = new WaitStrategies(driver, environmentConfig.explicitTimeoutSeconds());
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, environmentConfig.explicitTimeoutSeconds()), this);
    }

    protected void openRelativePath(String path) {
        driver.get(environmentConfig.appBaseUrl() + path);
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
