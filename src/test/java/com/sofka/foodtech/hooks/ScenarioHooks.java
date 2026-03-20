package com.sofka.foodtech.hooks;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.utils.EnvironmentReader;
import com.sofka.foodtech.utils.StorageCleaner;
import io.cucumber.java.Before;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class ScenarioHooks {
    @Before(order = 0)
    public void prepareScenario() {
        EnvironmentConfig environmentConfig = EnvironmentReader.load();
        WebDriver driver = ThucydidesWebDriverSupport.getDriver();
        driver.manage().window().setSize(new Dimension(1440, 900));
        StorageCleaner.clearBrowserState(driver, environmentConfig.loginUrl());
    }
}
