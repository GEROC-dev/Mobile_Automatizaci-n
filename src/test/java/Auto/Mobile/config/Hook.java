package Auto.Mobile.config;

import io.cucumber.java.After;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

public class Hook {
    @After
    public void resetAppAfterScenario() {

        WebDriver genericDriver = DriverFactory.GetDriver();

        if (genericDriver == null) {
            System.err.println("Teardown Fallido: El driver es nulo.");
            return;
        }

        AppiumDriver appiumDriver = (AppiumDriver) genericDriver;

        appiumDriver.close();
    }
}