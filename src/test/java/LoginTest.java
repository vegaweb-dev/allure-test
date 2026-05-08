import org.openqa.selenium.WebDriver; // IMPORTANTE: Agrega este import
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    // 1. Debes declarar la variable 'driver' aquí para que sea global en la clase
    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();

        if (System.getenv("CI") != null) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        // 2. Ahora sí puedes asignarle el valor
        driver = new ChromeDriver(options);
    }

    @Test
    public void testConexion() {
        driver.get("https://saucedemo.com"); // Una página clásica de práctica
        System.out.println("Navegador abierto correctamente: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Súper importante para no dejar procesos colgados
        }
    }
}
