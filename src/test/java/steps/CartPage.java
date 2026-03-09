package steps;

import utils.Hooks;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class CartPage {

    AppiumDriver driver;
    WebDriverWait wait;

    public CartPage(){
        driver = Hooks.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By carritoIcono = AppiumBy.xpath("//android.widget.ImageView[@content-desc='Displays number of items in your cart']");
    By tituloProducto = AppiumBy.id("com.saucelabs.mydemoapp.android:id/titleTV");
    By cantidadProducto = AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV");

    public void abrirCarrito(){
        wait.until(ExpectedConditions.elementToBeClickable(carritoIcono)).click();
    }

    public String obtenerNombreProducto(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tituloProducto)).getText();
    }

    public int obtenerCantidad(){
        String cantidad = wait.until(ExpectedConditions
                .visibilityOfElementLocated(cantidadProducto)).getText();
        return Integer.parseInt(cantidad);
    }

}