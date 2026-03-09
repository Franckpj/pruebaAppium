package utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.appium.java_client.AppiumDriver;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) throws Exception {

        DriverManager.setScenario(scenario);
        DriverManager.iniciarDriver();

    }

    @After
    public void tearDown() {

        DriverManager.screenShot();
        DriverManager.cerrarDriver();

    }

    public static AppiumDriver getDriver(){
        return DriverManager.getDriver();
    }
}