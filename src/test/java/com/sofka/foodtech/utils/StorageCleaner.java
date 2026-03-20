package com.sofka.foodtech.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public final class StorageCleaner {
    private StorageCleaner() {
    }

    public static void clearBrowserState(WebDriver driver, String loginUrl) {
        driver.manage().deleteAllCookies();
        driver.get(loginUrl);
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) driver;
        javascriptExecutor.executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        driver.manage().deleteAllCookies();
    }
}
