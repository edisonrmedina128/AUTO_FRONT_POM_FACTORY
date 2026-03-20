package com.sofka.foodtech.pages.waiter;

import com.sofka.foodtech.components.navigation.TopNavigationComponent;
import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.pages.base.BasePage;
import org.openqa.selenium.WebDriver;

public class WaiterLandingPage extends BasePage {
    private final TopNavigationComponent topNavigation;

    public WaiterLandingPage(WebDriver driver, EnvironmentConfig environmentConfig) {
        super(driver, environmentConfig);
        this.topNavigation = new TopNavigationComponent(driver, environmentConfig);
    }

    public boolean isAuthenticatedLandingVisible() {
        waits.untilUrlContains(driver, "/mesero");
        return currentUrl().contains("/mesero") && topNavigation.isVisible();
    }

    public boolean hasMeseroNavigationOption() {
        return topNavigation.hasMeseroOption();
    }

}
