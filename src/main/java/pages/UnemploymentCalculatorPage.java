package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(id = "TerminationDate") // תאריך הפסקת עבודה
    private WebElement terminationDateField;

    @FindBy(id = "AgeGroup") // בחירת גיל
    private WebElement ageDropdown;

    @FindBy(id = "btnNext")
    private WebElement nextButton;

    @FindBy(css = ".salary-input") // שדות להזנת שכר (רשימה)
    private List<WebElement> salaryInputs;

    // לוקייטורים לתוצאות החישוב (לפי סעיף 7)
    @FindBy(id = "DailyAverageSalary")
    private WebElement dailyAverageSalaryResult;

    @FindBy(id = "DailyUnemploymentBenefit")
    private WebElement dailyBenefitResult;

    @FindBy(id = "MonthlyUnemploymentBenefit")
    private WebElement monthlyBenefitResult;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void enterTerminationDate(String date) {
        terminationDateField.sendKeys(date);
    }

    public void selectAgeAbove28() {
        Select select = new Select(ageDropdown);
        select.selectByVisibleText("מעל 28");
    }

    public void clickContinue() {
        nextButton.click();
    }

    public void fillSalaries(String amount) {
        for (WebElement input : salaryInputs) {
            input.sendKeys(amount);
        }
    }

    // פונקציה לבדיקה שכל נתוני התוצאה מופיעים
    public boolean areResultsDisplayed() {
        return dailyAverageSalaryResult.isDisplayed() &&
                dailyBenefitResult.isDisplayed() &&
                monthlyBenefitResult.isDisplayed();
    }
}