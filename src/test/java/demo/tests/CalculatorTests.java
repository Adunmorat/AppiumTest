package demo.tests;

import demo.base.BaseTest;
import demo.pages.CalculatorPage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class CalculatorTests extends BaseTest {


    @Test(description = "Prueba de suma 1 + 1 = 2")
    public void testSum() throws Exception {
        CalculatorPage calc = new CalculatorPage(driver);
        calc.pressDigit(1);
        calc.add();
        calc.pressDigit(1);
        calc.equals();

        String texto = calc.readResult();
        Assert.assertTrue(texto.contains("2"),
                "Se esperaba que el texto contenga '2', pero fue: " + texto);

        // ---- Captura de pantalla ----
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Nombre dinámico con timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path destino = Path.of("target", "screenshots", "calc_testSum_" + timestamp + ".png");

        // Crear carpeta si no existe y copiar archivo
        Files.createDirectories(destino.getParent());
        Files.copy(screenshot.toPath(), destino);

        System.out.println("Screenshot guardado en: " + destino.toAbsolutePath());
}
}