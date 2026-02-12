package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InsuranceCalculatorPage extends BtlBasePage {

    @FindBy(id = "BirthDate") // יש לוודא ID מדויק באתר
    private WebElement birthDateField;

    @FindBy(id = "btnNext")
    private WebElement nextButton;

    @FindBy(css = "label[for='IsInvalidity_No']") // בחירת "לא" לקצבת נכות
    private WebElement invalidityNoRadio;

    // אלמנטים לתוצאות הסופיות
    @FindBy(id = "totalInsurance")
    private WebElement totalResultLabel;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillBirthDate(String date) {
        wait.until(ExpectedConditions.visibilityOf(birthDateField));
        birthDateField.sendKeys(date);
    }

    public void selectNoInvalidity() {
        invalidityNoRadio.click();
    }

    public void clickContinue() {
        nextButton.click();
    }

    public String getTotalResult() {
        return totalResultLabel.getText();
    }
}