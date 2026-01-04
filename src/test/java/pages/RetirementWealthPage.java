package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RetirementWealthPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;
    private JavascriptExecutor js;

    // Locators
    private By poweringInnovationSection = By.xpath("//h2[contains(text(), 'Powering innovation in ')]");
    private By AIMachineLearningTitle = By.xpath("//h2[contains(text(), 'Powering innovation in ')]/../..//div[@class='swiper-slide'][3]");
    private By AIMachineLearningText = By.xpath("//h2[contains(text(), 'Powering innovation in ')]/../..//div[@class='swiper-slide'][3]//div[@class='card-text small']");
    private By letsGetStartedButton = By.xpath("//a[@title=\"Let's get started\"]");

    public RetirementWealthPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    public void scrollToPoweringInnovationSection() {
        WebElement section = wait.until(ExpectedConditions.presenceOfElementLocated(poweringInnovationSection));
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
    }

    public String hoverAndCopyThirdTileText() {
        WebElement titleElement = driver.findElement(AIMachineLearningTitle);
        actions.moveToElement(titleElement).perform();

        wait.until(ExpectedConditions.visibilityOf(driver.findElement(AIMachineLearningText)));
        String text = driver.findElement(AIMachineLearningText).getText();

        return text;
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void clickLetsGetStartedButton() {
        wait.until(ExpectedConditions.elementToBeClickable(letsGetStartedButton)).click();
    }
}