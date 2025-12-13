package Auto.Mobile.config;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

public class DriverFactory {
    public static AndroidDriver driver;


    public static WebDriver GetDriver() {
        return driver;
    };
    public static void initializeDriver() throws Exception {
        DesiredCapabilities cap = new DesiredCapabilities();

        // Capabilities
        cap.setCapability("appium:--session-override", true);
        cap.setCapability("platformName", "Android");
        cap.setCapability("appium:device", "Android");
        cap.setCapability("appium:deviceName", "emulator-5554");
        cap.setCapability("appium:platformVersion", "11");
        cap.setCapability("appium:autoGrantPermissions", true);
        cap.setCapability("appium:noReset", true);
        cap.setCapability("appium:app", "C:\\Users\\germa\\Desktop\\Clases\\NTTDATA\\Examen\\Apps/mda-2.0.2-23.apk");


        // 2. Conectarse al servidor Appium (normalmente en el puerto 4723)
        URL url = new URL("http://127.0.0.1:4723/wd/hub");

        driver = new AndroidDriver(url, cap);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void quitDriver() {
            driver.quit();
        }
    }
