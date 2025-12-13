package Auto.Mobile.glue;

import Auto.Mobile.config.DriverFactory;
import Auto.Mobile.steps.HomeSteps;
import Auto.Mobile.steps.ProductSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;


public class StepDefinition {

    private WebDriver driver = DriverFactory.GetDriver();
    private HomeSteps homeSteps = new HomeSteps(driver);
    private ProductSteps productSteps = new ProductSteps(driver);

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {

    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        homeSteps.validarCargaGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUnidadesDelSiguienteProducto(int unidades, String producto) {

        homeSteps.seleccionarProducto(producto);

        productSteps.seleccionarUnidades(unidades);

        productSteps.validarUnidadesSeleccionadas(unidades);

        productSteps.agregarAlCarrito();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente(int unidades) {

        productSteps.validarContadorCarrito(unidades);
    }
}