package com.ejemplo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WikipediaTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Configuración requerida para entornos CI/CD sin interfaz gráfica
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        // Selenium 4 gestiona automáticamente el chromedriver
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testBusquedaWikipedia() {
        driver.get("https://es.wikipedia.org");

        // Localizar caja de búsqueda mediante XPath y enviar texto
        WebElement searchInput = wait.until(
            ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='search']"))
        );
        searchInput.sendKeys("Selenium");

        // Localizar y hacer clic en el botón de búsqueda
        WebElement searchButton = driver.findElement(By.xpath("//form[@id='searchform']//button"));
        searchButton.click();

        // Validar que el título de la página resultante contenga la palabra buscada
        wait.until(ExpectedConditions.titleContains("Selenium"));
        String pageTitle = driver.getTitle();

        assertTrue(pageTitle.contains("Selenium"), "El título debería contener la palabra 'Selenium'");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}