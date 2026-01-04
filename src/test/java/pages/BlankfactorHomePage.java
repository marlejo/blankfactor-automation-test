package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BlankfactorHomePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // Locators
    private By acceptButton = By.cssSelector("//button");
    private By industriesMenu = By.xpath("//ul[@id='menu-main-menu']//a[@href='https://blankfactor.com/industries/']");
    private By retirementWealthLink = By.xpath("//div[@class='mega-menu__relative']//a[@href='https://blankfactor.com/industries/retirement-and-wealth/']");

    public BlankfactorHomePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void acceptPolicy() {
        try {
            WebElement acceptButton = wait.until(ExpectedConditions.visibilityOfElementLocated(this.acceptButton));
            if (acceptButton.isDisplayed()) {
                acceptButton.click();
            }
        } catch (Exception ignored) {
        }
    }

    public void mouseoverToIndustries() {
        WebElement industriesElement = driver.findElement(industriesMenu);
        actions.moveToElement(industriesElement).perform();
    }

    public void openRetirementAndWealth() {
        wait.until(ExpectedConditions.elementToBeClickable(retirementWealthLink)).click();
    }
}
