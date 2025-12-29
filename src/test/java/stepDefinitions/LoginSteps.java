package stepDefinitions;

import Pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Properties;

import static org.junit.Assert.assertEquals;

public class LoginSteps {
    public WebDriver driver;
    public ChromeOptions chromeOptions;
    public DesiredCapabilities capabilities;
    public Properties properties;
    public FileInputStream fis;
    public String envurl;
    LoginPage loginPage;

    public WebDriver getDriver(){
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
        capabilities = new DesiredCapabilities();
        chromeOptions = new ChromeOptions();
        capabilities.setCapability("build", "Handle Auth");
        chromeOptions.addArguments (new String[]{"--remote-allow-origins=*"});
        chromeOptions.addArguments (new String[]{"--incognito"});
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        return driver;
    }

    @Given("NPA User is on the login page")
    public void user_is_on_the_login_page() {
        try {
            properties = new Properties();
            fis = new FileInputStream("resources/config.properties");
            properties.load(fis);
            envurl = properties.getProperty("DefaultUrl");
            getDriver().get(envurl);
            loginPage = new LoginPage (driver, chromeOptions);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @When("User clicks on login button")
    public void user_clicks_login()
    {
            try {
                loginPage.clickNPALoginButton();
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e.toString());
            }
    }

    @When("User enters valid {string}")
    public void userEntersValid(String usernamepassword) {
        try {
            String URL = driver.getCurrentUrl();
            String subURL = URL.substring(0, 8);
            String s = subURL+usernamepassword+"@"+URL.substring(8);
            driver.get(s);
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }
    }

    @Then("User (string) should logged in successfully")
    public void userShouldLoggedInSuccessfully (String usernamepassword) {
        try {
            List<WebElement> elements = loginPage.checkOperatorProfileMenu();
            if (elements.isEmpty()) {
                loginPage.takeScreenshot();
                LogEntries logEntries = loginPage.consoleLog();
                if (logEntries.getAll().isEmpty()) {
                    boolean isLoggedIn = false;
                    Assert.assertTrue("Login failed: welcome message not displayed", isLoggedIn);
                    driver.quit();
                }
            } else {
                loginPage.clickOperatorProfileMenu();
                Thread.sleep(2000);
                String ProfileIcontxt = loginPage.getOperatorProfileText();
                // Split the string by colon
                String[] parts = usernamepassword.split(":");
                String beforeColon = parts[0];
                assertEquals(ProfileIcontxt, beforeColon);
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    @When ("User click on log-off button")
    @Then("User should be logged out")
    public void userShouldBeLoggedOut() {
        loginPage.clickNPALogOffButton();
    }


    // @And("User should close the browser")
    // public void userShouldClose TheBrowser() {
    // driver.quit();
    // }

    @AfterStep
    public void Capture (Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Step Screenshot");

            // Below code attach screenshot as downloadable button in serenity repot
            File tempFile = File.createTempFile("screenshot-", ".png");
            FileOutputStream fos = new FileOutputStream(tempFile);
            fos.write(screenshot);

            Serenity.recordReportData()
                    .withTitle("Custom Screenshot")
                    .downloadable()
                    .fromFile(tempFile.toPath());


        } catch (Exception e) {
            System.out.println(e.toString());
        }

    }

    @After
    public void Closedriver (Scenario scenario)
    {
        String AppURL = driver.getCurrentUrl();

        //For attaching in cucumber report
        scenario.attach(AppURL.getBytes(), "text/plain", "Application URL");

        //For attaching serenity report
        Serenity.recordReportData()
                .withTitle("Application URL")
                .andContents("<a href='" + AppURL + "' target='_blank'>" + AppURL + "</a>");

        driver.quit();
    }

}
