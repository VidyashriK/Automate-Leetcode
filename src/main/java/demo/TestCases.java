package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration; 
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.StaleElementReferenceException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Enable detailed logging
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Log file for ChromeDriver
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Browser setup
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();
    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");

        // Step 1: Open LeetCode
        driver.get("https://leetcode.com/");
        System.out.println("Title is: " + driver.getTitle());

        // Step 2: Validate URL
        if (driver.getCurrentUrl().contains("leetcode")) {
            System.out.println("The URL of the Leetcode homepage contains \"leetcode\"");
        } else {
            System.out.println("The URL of the Leetcode homepage does not contain \"leetcode\"");
        }

        System.out.println("end Test case: testCase01");

        // Step 3: Navigate to Problemset page
        System.out.println("Start Test case: testCase02");

        WebElement questionLink = driver.findElement(By.xpath("//*[@id='product']/div/div/div[1]/div/a"));
        questionLink.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.urlContains("problemset"));

        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL is: " + currentUrl);

        if (currentUrl.contains("problemset")) {
            System.out.println("Currently on Problemset page");
        } else {
            System.out.println("Currently not on Problemset page");
        }

        // Wait for the list to load properly
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("(//a[contains(@href,'/problems/') and contains(@class,'rounded')])[2]"))
        );

        // Updated locator to exclude pinned question
        List<WebElement> questionLinks = driver.findElements(
            By.xpath("(//a[contains(@href,'/problems/') and contains(@class,'rounded')])[position()>1]/div/div[2]")
        );

        System.out.println("Total questions found: " + questionLinks.size());
        System.out.println("---- First 5 Questions ----");

        for (int i = 0; i < Math.min(5, questionLinks.size()); i++) {
            try {
                System.out.println((i + 1) + ". " + questionLinks.get(i).getText());
            } catch (StaleElementReferenceException e) {
                // Re-locate in case of DOM refresh
                WebElement question = driver.findElements(
                    By.xpath("(//a[contains(@href,'/problems/') and contains(@class,'rounded')])[position()>1]/div/div[2]")
                ).get(i);
                System.out.println((i + 1) + ". " + question.getText());
            }
        }

        // Check that the first question is "Two Sum"
        WebElement firstQuestion = driver.findElements(
            By.xpath("(//a[contains(@href,'/problems/') and contains(@class,'rounded')])[position()>1]/div/div[2]")
        ).get(0);

        if (firstQuestion.getText().contains("Two Sum")) {
            System.out.println("The first question is correctly displayed as 'Two Sum'");
        } else {
            System.out.println("The first question is not 'Two Sum'");
        }

        System.out.println("end Test case: testCase02");


        System.out.println("Start Test case: testCase03");
        System.out.println("Description: Open the 'Two Sum' problem and verify the URL contains 'two-sum'.");

        // Locate and click on the first problem ("Two Sum")
        WebElement twoSumLink = driver.findElement(
            By.xpath("(//a[contains(@href,'/problems/') and contains(@class,'rounded')])[2]"));
        twoSumLink.click();

        // Wait until the problem page loads
        wait.until(ExpectedConditions.urlContains("two-sum"));

        String problemUrl = driver.getCurrentUrl();
        System.out.println("Opened Problem URL: " + problemUrl);

        // Verify the URL contains "two-sum"
        if (problemUrl.contains("two-sum")) {
            System.out.println("The URL of the problem contains 'two-sum' Test Passed!");
        } else {
            System.out.println("The URL of the problem does not contain 'two-sum' Test Failed!");
        }

        System.out.println("end Test case: testCase03");


        System.out.println("Start Test case: testCase04");

    try {
        // Wait for the Submissions tab to be clickable and click it
        WebElement submissionsTab = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"description_tabbar_outer\"]/div[1]/div/div[7]")));
        submissionsTab.click();

        // Wait for the "Register or Login" message to appear
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Register or Log in')]")));

        // Verify the message text
        String text = message.getText();
        System.out.println("Text displayed: " + text);

        if (text.contains("Register or Log in")) {
            System.out.println("PASS: The message 'Register or Login' is displayed.");
        } else {
            System.out.println("FAIL: The expected message is not displayed.");
        }

    } catch (Exception e) {
        System.out.println("FAIL: Exception occurred - " + e.getMessage());
    }

    System.out.println("end Test case: testCase04");
    }

}
