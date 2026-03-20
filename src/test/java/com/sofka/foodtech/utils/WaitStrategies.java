package com.sofka.foodtech.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitStrategies {
    private final WebDriverWait wait;

    public WaitStrategies(WebDriver driver, int timeoutInSeconds) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
    }

    public WebElement untilVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public WebElement untilClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public boolean untilUrlContains(WebDriver driver, String fragment) {
        return wait.until(ExpectedConditions.urlContains(fragment));
    }

    public boolean untilInvisible(WebElement element) {
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }
}
