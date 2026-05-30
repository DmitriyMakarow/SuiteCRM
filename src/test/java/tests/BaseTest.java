package tests;

import jdk.jfr.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pages.*;
import step.AccountStep;
import step.ContactStep;
import step.LoginStep;

import java.util.HashMap;

public class BaseTest {

    protected WebDriver driver;
    protected BasePage basePage;
    protected MainPage mainPage;
    protected AccountPage accountPage;
    protected ContactPage contactPage;
    protected LoginStep loginStep;
    protected AccountStep accountStep;
    protected ContactStep contactStep;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true, description = "Настройка браузера")
    @Description("Настройка браузера")
    public void setUp(@Optional("chrome") String browser, ITestContext iTestContext) {
        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            HashMap<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("credentials_enable_service", false);
            chromePrefs.put("profile.password_manager_enabled", false);
            options.setExperimentalOption("prefs", chromePrefs);
            options.addArguments("--incognito");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-infobars");
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            driver.manage().window().maximize();
        }
        basePage = new BasePage(driver) {
            @Override
            public BasePage isPageOpened() {
                return null;
            }
        };
        mainPage = new MainPage(driver);
        accountPage = new AccountPage(driver);
        contactPage = new ContactPage(driver);
        loginStep = new LoginStep(driver);
        accountStep = new AccountStep(driver);
        contactStep = new ContactStep(driver);
        iTestContext.setAttribute("driver", driver);
    }

    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
    @Description("Закрытие браузера")
    public void tearDown() {
        driver.quit();
    }
}
