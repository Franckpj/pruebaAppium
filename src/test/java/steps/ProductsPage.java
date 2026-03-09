package steps;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import io.appium.java_client.AppiumBy;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;


public class ProductsPage {
    AndroidDriver driver;
    WebDriverWait wait;

    public ProductsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    By productsTitle = By.xpath("//android.widget.TextView[@resource-id=\"com.saucelabs.mydemoapp.android:id/productTV\"]");
    //android.widget.TextView[@text='Products']
    public void validarCargaProductos() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(productsTitle));

    }

        public void agregarProducto(String producto, int unidades) {

            By imgProducto = AppiumBy.accessibilityId(producto);

         //try {
             wait.until(ExpectedConditions.elementToBeClickable(imgProducto)).click();

             // 2. Botón Add to Cart en la pantalla de detalle
             By btnAdd = AppiumBy.accessibilityId("Tap to add product to cart");

             // 3. Agregar las unidades
             for (int i = 0; i < unidades; i++) {
                 wait.until(ExpectedConditions.elementToBeClickable(btnAdd)).click();
             }
         //}catch (Exception e){
          //   DriverManager.getScenario().log("Producto no encontrado en la aplicación: " + producto);
         //}
        }

    //driver.findElement(By.ByXPath("//android.widget.TextView[@content-desc="Predicted app: My Demo App"]")).click;
}
