package utils;

import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static AndroidDriver driver;
    private static Scenario scenario;

    public static void setScenario(Scenario sc) {
        scenario = sc;
    }

    //AQUIIIIII
    public static Scenario getScenario(){
        return scenario;
    }
    /// FINNNNN

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void iniciarDriver() throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "14");
        caps.setCapability("deviceName", "Pixel 6 API 34");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("app", "C:\\Users\\USER\\Documents\\mda-2.0.2-23.apk");
        caps.setCapability("appPackage", "com.saucelabs.mydemoapp.android");
        caps.setCapability("appActivity", "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                caps
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void cerrarDriver() {

        if (driver != null) {
            driver.quit();
        }

    }

    public static void screenShot() {

        if (scenario != null && driver != null) {

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Screenshot");

        }
    }
}