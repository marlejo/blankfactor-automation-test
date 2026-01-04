package stepDefinitions;

import pages.BlankfactorHomePage;
import pages.ContactPage;
import pages.RetirementWealthPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class BlankfactorStepDefinitions {

    private WebDriver driver;
    private BlankfactorHomePage homePage;
    private RetirementWealthPage retirementPage;
    private ContactPage contactPage;
    private String copiedText;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        homePage = new BlankfactorHomePage(driver);
        retirementPage = new RetirementWealthPage(driver);
        contactPage = new ContactPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I navigate to {string}")
    public void iNavigateToAndAcceptCookies(String url) {
        driver.get(url);
        homePage.acceptPolicy();
    }

    @When("I open Retirement and Wealth from Industries menu")
    public void iOpenFromIndustriesMenu() {
        homePage.mouseoverToIndustries();
        homePage.openRetirementAndWealth();
    }

    @When("I copy text from the third tile in Powering innovation section")
    public void iCopyTextFromTheThirdTileInSection() {
        retirementPage.scrollToPoweringInnovationSection();
        copiedText = retirementPage.hoverAndCopyThirdTileText();
        System.out.println("Copied text from third tile: " + copiedText);
    }

    @When("I click on Let's get started button at the bottom")
    public void iClickOnButtonAtTheBottom() {
        retirementPage.scrollToBottom();
        retirementPage.clickLetsGetStartedButton();
    }

    @Then("I verify the contact page URL is {string} and the title is {string}")
    public void iVerifyTheContactPageURLAndPrintTheTitle(String url, String title) {
        contactPage.waitForPageLoad();

        Assert.assertEquals(driver.getCurrentUrl(), url);

        Assert.assertEquals(driver.getTitle(), title);
    }
}