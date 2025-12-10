package com.epam.training.guillermina_ritta;


import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import java.util.logging.Logger;


// utilizando TestNG
public class LoginAutomation {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void login() {
        loginPage.navigateToLogin();
        loginPage.performLogin("testuser", "password123");

        // ASSERT – validación post-login
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("dashboard"),
                "El login no fue exitoso. URL actual: " + currentUrl
        );
    }

    @AfterMethod
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}

// es lo mismo que si creara otro archivo LoginPage.java
class LoginPage {

    private final WebDriver driver;
    private static final Logger logger = Logger.getLogger(LoginPage.class.getName());

    // constructor
    public LoginPage( WebDriver driver) {
        this.driver = driver;
    }


    // metodos comunes
    public void navigateToLogin() {
        try {
            logger.info("Navegando a la página de login...");
            driver.get("https://www.epam.com/login");
        }
        catch (Exception e) {
            throw new RuntimeException("Error navegando a la página de login: " + e.getMessage(), e);
        }
    }

    // FACADE patron que sirve para:
    //👉 Ocultar la complejidad interna
    //👉 Exponer una interfaz simple y clara
    //👉 Agrupar varias acciones en un método más fácil de usar

    public void performLogin(String user, String pass) {
        logger.info("Ingresando credenciales...");
        WebElement username = driver.findElement(By.id("user_id"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement login = driver.findElement(By.name("submit"));

        username.sendKeys(user);
        logger.info("Usuario ingresado");
        password.sendKeys(pass);
        logger.info("Contraseña ingresada");
        login.click();
        logger.info("Login enviado");
    }

}
