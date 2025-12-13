package Auto.Mobile.view;

import org.openqa.selenium.By;

public class Homeview {

    public static By productsTitle = By.xpath("//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/productTV\"]");


    private static final String XPATH_PRODUCTOS =
            "//android.widget.ImageView[@content-desc='%s']";

    public static By getProductImageLocator(String nombreProducto) {
        return By.xpath(String.format(XPATH_PRODUCTOS, nombreProducto));
    }
}