package demo.pages;


import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class CalculatorPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;


    public CalculatorPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }


    // Localizadores
    private final By btn0 = AppiumBy.id("com.hihonor.calculator:id/digit_0");
    private final By btn1 = AppiumBy.id("com.hihonor.calculator:id/digit_1");
    private final By btn2 = AppiumBy.id("com.hihonor.calculator:id/digit_2");
    private final By btn3 = AppiumBy.id("com.hihonor.calculator:id/digit_3");
    private final By btn4 = AppiumBy.id("com.hihonor.calculator:id/digit_4");
    private final By btn5 = AppiumBy.id("com.hihonor.calculator:id/digit_5");
    private final By btn6 = AppiumBy.id("com.hihonor.calculator:id/digit_6");
    private final By btn7 = AppiumBy.id("com.hihonor.calculator:id/digit_7");
    private final By btn8 = AppiumBy.id("com.hihonor.calculator:id/digit_8");
    private final By btn9 = AppiumBy.id("com.hihonor.calculator:id/digit_9");
    private final By btnAdd = AppiumBy.id("com.hihonor.calculator:id/op_add");
    private final By btnEq = AppiumBy.id("com.hihonor.calculator:id/eq");
    private final By result = AppiumBy.id("com.hihonor.calculator:id/formula");


    private void tap(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }


    public void pressDigit(int d) {
        switch (d) {
            case 0 -> tap(btn0);
            case 1 -> tap(btn1);
            case 2 -> tap(btn2);
            case 3 -> tap(btn3);
            case 4 -> tap(btn4);
            case 5 -> tap(btn5);
            case 6 -> tap(btn6);
            case 7 -> tap(btn7);
            case 8 -> tap(btn8);
            case 9 -> tap(btn9);
            default -> throw new IllegalArgumentException("Solo dígitos 0-9");
        }
    }


    public void add() { tap(btnAdd); }
    public void equals() { tap(btnEq); }


    public String readResult() {
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(result));
        return e.getText();
    }
}