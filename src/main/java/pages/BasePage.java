package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * מחלקה אבסטרקטית המהווה בסיס לכל דפי האתר.
 * מחלקה זו מאתחלת את הדרייבר ואת האלמנטים של הדף.
 */
public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * קונסטרקטור המקבל WebDriver
     * @param driver הדרייבר שמועבר מהטסט
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;

        // אתחול האלמנטים המוגדרים באמצעות @FindBy בכל מחלקה יורשת
        PageFactory.initElements(driver, this);

        // הגדרת המתנה דינמית גנרית של 10 שניות לשימוש בדפים
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
}