package com.sofka.foodtech.components.navigation;

import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.utils.WaitStrategies;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class TopNavigationComponent {
    private final WaitStrategies waits;

    @FindBy(xpath = "//nav")
    private WebElement navigation;

    @FindBy(xpath = "//nav//*[normalize-space()='Mesero']")
    private WebElement meseroOption;

    public TopNavigationComponent(WebDriver driver, EnvironmentConfig environmentConfig) {
        this.waits = new WaitStrategies(driver, environmentConfig.explicitTimeoutSeconds());
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, environmentConfig.explicitTimeoutSeconds()), this);
    }

    public boolean isVisible() {
        waits.untilVisible(navigation);
        return navigation.isDisplayed();
    }

    public boolean hasMeseroOption() {
        waits.untilVisible(meseroOption);
        return meseroOption.isDisplayed();
    }
}
