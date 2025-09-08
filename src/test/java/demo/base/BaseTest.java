package demo.base;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.Augmenter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.net.URL;
import java.time.Duration;


public class BaseTest {
    protected AndroidDriver driver;


    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
// Variables de entorno o System Properties para configuración
        String deviceName = System.getProperty("DEVICE_NAME", System.getenv().getOrDefault("DEVICE_NAME", "HONOR Magic5 Lite 5G"));
        String udid = System.getProperty("UDID", System.getenv().getOrDefault("UDID", "AWYR6R3620002132"));
        String platformVersion = System.getProperty("PLATFORM_VERSION", System.getenv().getOrDefault("PLATFORM_VERSION", "13"));
        String appPackage = System.getProperty("APP_PACKAGE", System.getenv().getOrDefault("APP_PACKAGE", "com.hihonor.calculator"));
        String appActivity = System.getProperty("APP_ACTIVITY", System.getenv().getOrDefault("APP_ACTIVITY", "com.hihonor.calculator.Calculator"));
        String serverUrl = System.getProperty("APPIUM_SERVER", System.getenv().getOrDefault("APPIUM_SERVER", "http://127.0.0.1:4723/wd/hub"));


        UiAutomator2Options opts = new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setUdid(udid)
                .setPlatformName("Android")
                .setPlatformVersion(platformVersion)
                .setAutomationName("UiAutomator2")
                .setAppPackage(appPackage)
                .setAppActivity(appActivity)
                .setNoReset(true);


// Inicia la sesión con Appium server
        URL url = new URL(serverUrl);
        driver = new AndroidDriver(url, opts);


        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));


// Habilita opciones de ScreenShot en reports
        driver = (AndroidDriver) new Augmenter().augment(driver);
    }


    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}