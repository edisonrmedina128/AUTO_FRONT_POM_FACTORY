package com.sofka.foodtech.stepdefinitions.login;

import com.sofka.foodtech.data.CredentialProvider;
import com.sofka.foodtech.models.Credentials;
import com.sofka.foodtech.models.EnvironmentConfig;
import com.sofka.foodtech.pages.login.LoginPage;
import com.sofka.foodtech.pages.waiter.WaiterLandingPage;
import com.sofka.foodtech.utils.EnvironmentReader;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class LoginAccessStepDefinitions {
    private WebDriver driver;
    private EnvironmentConfig environmentConfig;
    private Credentials credentials;
    private LoginPage loginPage;
    private WaiterLandingPage waiterLandingPage;

    @Before(order = 1)
    public void initialisePages() {
        this.driver = ThucydidesWebDriverSupport.getDriver();
        this.environmentConfig = EnvironmentReader.load();
        this.credentials = CredentialProvider.loadFromEnvironment();
        this.loginPage = new LoginPage(driver, environmentConfig);
        this.waiterLandingPage = new WaiterLandingPage(driver, environmentConfig);
    }

    @Given("the FoodTech access screen is available")
    public void theFoodTechAccessScreenIsAvailable() {
        loginPage.open();
        Assert.assertTrue("Expected to be on the login URL.", loginPage.currentUrl().contains(environmentConfig.loginPath()));
    }

    @Given("a FoodTech operator is on the access screen")
    public void aFoodTechOperatorIsOnTheAccessScreen() {
        loginPage.open();
    }

    @Given("a person is on the access screen")
    public void aPersonIsOnTheAccessScreen() {
        loginPage.open();
    }

    @When("the operator signs in with valid access credentials")
    public void theOperatorSignsInWithValidAccessCredentials() {
        loginPage.signIn(credentials.identifier(), credentials.validPassword(), false);
    }

    @When("the person signs in with rejected access credentials")
    public void thePersonSignsInWithRejectedAccessCredentials() {
        loginPage.signIn(credentials.identifier(), credentials.invalidPassword(), false);
    }

    @Then("the operator is admitted to the main application")
    public void theOperatorIsAdmittedToTheMainApplication() {
        Assert.assertTrue("Expected the authenticated landing page to be visible.", waiterLandingPage.isAuthenticatedLandingVisible());
        Assert.assertTrue("Expected the Mesero navigation option to be visible.", waiterLandingPage.hasMeseroNavigationOption());
    }

    @Then("access is denied with a visible invalid credentials message")
    public void accessIsDeniedWithAVisibleInvalidCredentialsMessage() {
        Assert.assertTrue(
                "Expected the invalid credentials message to be visible.",
                loginPage.isInvalidCredentialsMessageVisible()
        );
        Assert.assertFalse(
                "The user should remain outside the authenticated /mesero area.",
                driver.getCurrentUrl().contains("/mesero")
        );
    }
}
