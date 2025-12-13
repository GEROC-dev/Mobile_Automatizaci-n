package Auto.Mobile.view;

import org.openqa.selenium.By;

public class Productview {

    // Botón para incrementar las unidades (+)
    public static By increaseUnitButton = By.id("com.saucelabs.mydemoapp.android:id/plusIV");

    // Campo que muestra el número de unidades actual
    public static By quantityDisplay = By.id("com.saucelabs.mydemoapp.android:id/noTV");

    // Botón principal para añadir al carrito
    public static By addToCartButton = By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    // Campo que muestra el número de unidades agregadas al carro
    public static By numero_de_items_en_carro = By.id("com.saucelabs.mydemoapp.android:id/cartTV");
}