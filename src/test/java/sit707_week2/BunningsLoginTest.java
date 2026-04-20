package sit707_week2;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BunningsLoginTest {

    private WebDriver driver;
    private WebDriverWait wait;

    // Practice login page - built for Selenium testing
    private static final String LOGIN_URL =
        "https://practicetestautomation.com/practice-test-login/";

    // These are the REAL working credentials for this practice site
    private static final String VALID_EMAIL    = "student";
    private static final String VALID_PASSWORD = "Password123";

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver",
            "/opt/homebrew/bin/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, 15);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    private void attemptLogin(String username, String password)
            throws InterruptedException {
        driver.get(LOGIN_URL);

        // Wait for username field to appear
        WebElement userField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("username")));
        userField.clear();
        userField.sendKeys(username);

        // Wait for password field
        WebElement pwdField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("password")));
        pwdField.clear();
        pwdField.sendKeys(password);

        // Click submit button
        WebElement submitBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("submit")));
        submitBtn.click();

        Thread.sleep(3000);
    }

    // TC1 - valid username + correct password => redirects away from login
    @Test
    public void testValidLogin() throws InterruptedException {
        attemptLogin(VALID_EMAIL, VALID_PASSWORD);
        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(
            "TC1 FAILED: Expected redirect away from login page",
            currentUrl.contains("practice-test-login"));
    }

    // TC2 - valid username + wrong password => stays on login page
    @Test
    public void testInvalidPassword() throws InterruptedException {
        attemptLogin(VALID_EMAIL, "wrongPassword!");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            "TC2 FAILED: Expected to stay on login page",
            currentUrl.contains("practice-test-login"));
    }

    // TC3 - invalid username => stays on login page
    @Test
    public void testInvalidEmail() throws InterruptedException {
        attemptLogin("wronguser", "anyPassword123");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            "TC3 FAILED: Expected to stay on login page",
            currentUrl.contains("practice-test-login"));
    }

    // TC4 - empty fields => stays on login page
    @Test
    public void testEmptyFields() throws InterruptedException {
        attemptLogin("", "");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
            "TC4 FAILED: Expected to stay on login page",
            currentUrl.contains("practice-test-login"));
    }
}