package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class TestBase {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // הגדרת הדרייבר באופן אוטומטי
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // פתיחה במסך מלא

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // כניסה לאתר ביטוח לאומי
        driver.get("https://b2b.btl.gov.il/");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            // driver.quit(); // ניתן להוציא מהערה כדי שהדפדפן ייסגר בסוף
        }
    }
}