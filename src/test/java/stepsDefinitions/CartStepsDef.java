package stepsDefinitions;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.junit.Assert;
import utils.DriverManager;
import steps.ProductsPage;
import steps.CartPage;

import java.net.MalformedURLException;

import static utils.DriverManager.screenShot;

public class CartStepsDef {

    AndroidDriver driver;
    ProductsPage productsPage;
    CartPage cartPage;
    int unidades;
    String nombreProducto;
    int cantidadAgregada;

    @Given("estoy en la aplicacion de SauceLabs")
    public void estoy_en_la_aplicacion_de_SauceLabs() throws Exception {

        driver = DriverManager.getDriver();
        productsPage = new ProductsPage(driver);
        //productsPage.abrirAplicacion();
        cartPage = new CartPage();
        //screenShot();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void valido_que_carguen_correctamente_los_productos_en_la_galeria(){

            productsPage.validarCargaProductos();
            screenShot();
    }

    @When("agrego {int} del siguiente producto {string}")
        public void agrego_unidades_del_siguiente_producto(int unidades, String producto){

            this.unidades = unidades;
            this.nombreProducto = producto;
            this.cantidadAgregada = unidades;

            productsPage.agregarProducto(producto, unidades);
            screenShot();
        }
    @Then("valido el carrito de compra actualice correctamente")
        public void valido_el_carrito_de_compra_actualice_correctamente(){

        cartPage.abrirCarrito();

        String producto = cartPage.obtenerNombreProducto();
        int cantidad = cartPage.obtenerCantidad();

        Assert.assertEquals(nombreProducto, producto);
        Assert.assertEquals(cantidadAgregada, cantidad);

        screenShot();

        }



    }



