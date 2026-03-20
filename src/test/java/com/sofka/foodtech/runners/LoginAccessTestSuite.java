package com.sofka.foodtech.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/login/login_access.feature",
        glue = "com.sofka.foodtech",
        plugin = {"pretty"},
        tags = "@login"
)
public class LoginAccessTestSuite {
}
