package Auto.Mobile.steps;

import Auto.Mobile.view.Homeview;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeSteps {

    private WebDriver driver;

    public HomeSteps(WebDriver driver){
        this.driver = driver;
    }

    public void validarCargaGaleria() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(Homeview.productsTitle));
    }

    public void seleccionarProducto(String producto) {
        driver.findElement(Homeview.getProductImageLocator(producto)).click();
    }
}