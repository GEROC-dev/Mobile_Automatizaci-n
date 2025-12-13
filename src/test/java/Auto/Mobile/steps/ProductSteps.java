package Auto.Mobile.steps;

import Auto.Mobile.view.Productview;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.junit.Assert;

public class ProductSteps {

    private WebDriver driver;
    public ProductSteps(WebDriver driver){
        this.driver = driver;
    }

    //Cantidad deseada
    public void seleccionarUnidades(int unidades) {
        for (int i = 1; i < unidades; i++) {
            driver.findElement(Productview.increaseUnitButton).click();
        }
    }

    //validación de unidades
    public void validarUnidadesSeleccionadas(int unidadesEsperadas) {
        String unidadesActuales = driver.findElement(Productview.quantityDisplay).getText();
        Assert.assertEquals("Las unidades seleccionadas no coinciden con las esperadas.",
                String.valueOf(unidadesEsperadas), unidadesActuales);
    }

    public void agregarAlCarrito() {
        driver.findElement(Productview.addToCartButton).click();
    }


    public void validarContadorCarrito(int unidades) {
        WebElement contadorCarrito = driver.findElement(Productview.numero_de_items_en_carro);

        int itemsEnCarro = Integer.parseInt(contadorCarrito.getText());

        // Asumiendo que esta es la única acción, la validación estricta sería que itemsEnCarro = unidades.
        Assert.assertEquals("El contador del carrito no refleja la cantidad agregada.",
                unidades, itemsEnCarro);
    }
}