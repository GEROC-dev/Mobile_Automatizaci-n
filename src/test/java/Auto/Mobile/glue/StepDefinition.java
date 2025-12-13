package Auto.Mobile.glue;

import Auto.Mobile.config.DriverFactory;
import Auto.Mobile.steps.HomeSteps;
import Auto.Mobile.steps.ProductSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
// Importar tu clase que maneja el driver (ej: DriverContext o BaseTest)

public class StepDefinition {

    private WebDriver driver = DriverFactory.GetDriver();
    private HomeSteps homeSteps = new HomeSteps(driver);
    private ProductSteps productSteps = new ProductSteps(driver);

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        // Lógica de inicio de app, si es necesaria, va aquí.
        // O simplemente se asume que la app está abierta por un Hook de Cucumber.
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        homeSteps.validarCargaGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {
        // 1. HOME: Selecciona el producto (va a la vista de detalle)
        homeSteps.seleccionarProducto(producto);

        // 2. PRODUCTO: Selecciona las unidades
        productSteps.seleccionarUnidades(unidades);

        // 3. PRODUCTO: Valida que el display muestre las unidades correctas
        productSteps.validarUnidadesSeleccionadas(unidades);

        // 4. PRODUCTO: Agrega al carrito
        productSteps.agregarAlCarrito();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente(int unidades) {
        // Sumamos las unidades de todos los escenarios para una validación más robusta
        // Para este ejemplo, solo validaremos la última cantidad agregada.
        // Asume que solo agregamos 1 item de ese tipo.
        // Si el total acumulado es 4 (1+1+2), deberías pasar 4.
        productSteps.validarContadorCarrito(unidades);
    }
}