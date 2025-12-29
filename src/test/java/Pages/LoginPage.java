package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LoggingPreferences;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;

public class LoginPage {

    WebDriver driver;
    ChromeOptions chromeOptions;
    By loginNPAButton = By.id("loginText2");

    public LoginPage (WebDriver driver, ChromeOptions chromeOptions) {
        this.driver = driver;
        this.chromeOptions = chromeOptions;
    }

    public void takeScreenshot() {
        File screenshot = (File) ((TakesScreenshot)driver).getScreenshotAs (OutputType.FILE);
        File destination = new File("screenshot.png");
        try {
            FileHandler.copy(screenshot, destination);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public LogEntries consoleLog() {
        LoggingPreferences logPrefs = new LoggingPreferences();
        logPrefs.enable("browser", Level.ALL);
        chromeOptions.setCapability("goog:logging Prefs", logPrefs);
        for (LogEntry entry: driver.manage().logs().get("browser")) {
            System.out.println("Console Log: " + entry.getMessage());
        }
        // LogEntries logEntries driver.manage().logs().get("browser");
        // return logEntries;
        return driver.manage().logs().get("browser");
    }

    public void clickNPALoginButton()
    {
        driver.findElement(loginNPAButton).click();
    }

    public List<WebElement> checkOperatorProfileMenu() {
        return driver.findElements(By.xpath("//*[@id=\"RULE_KEY } \"]/div[3]/div/div/div[2]/div/div/span/a"));
    }


    public void clickOperatorProfileMenu()
    { driver.findElement(By.xpath("//*[@id=\"RULE_KEY \"]/div[3]/div/div/div[2]/div/div/span/a")).click();

    }

    public String getOperatorProfileText()
    {
        return driver.findElement(By.xpath("//*[@id=\"RULE_KEY \"]/div[3]/div/div/div[2]/div/div/span/a")).getText();
    }

    public void clickNPALogOffButton()
    {
        List<WebElement> logoffelement = driver.findElements(By.xpath("//*[@id= \"pyNavigation1740992774779\"]/li/a[contains(@data-click, 'logoff')]"));
        if(!logoffelement.isEmpty())
        {
            //element found
            driver.findElement(By.xpath("//*[@id=\"pyNavigation1740992774779\"] /li/a[contains(@data-click, 'logoff')]")).click();
        }
        else {
            // element not found
            // driver.quit();
        }
    }
}
