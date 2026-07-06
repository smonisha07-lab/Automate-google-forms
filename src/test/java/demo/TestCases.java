package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
        @Test
public void testCase01() throws InterruptedException {
    System.out.println("Start of  test case1");
       Wrappers wrapper= new Wrappers(driver);
       wrapper.navigateTo("https://forms.gle/wjPkzeSEk1CM7KgGA");
       wrapper.fill1stTextBox("Crio Learner");
    long currentTime = java.time.Instant.now().getEpochSecond();
String reason = "I want to be the best QA Engineer! " + currentTime;
       wrapper.fill2ndTextBox(reason);
       wrapper.experience();
       wrapper.course();
       wrapper.adressed();
       LocalDate date = LocalDate.now().minusDays(7);
        String formattedDate = date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        wrapper.selectDate(formattedDate);
        wrapper.enterTime("07", "30");
       String msg= wrapper.submit();
       Assert.assertEquals(msg,   "Thanks for your response, Automation Wizard!", "Confirmation message does not match.");
      System.out.println(msg);
    System.out.println("Test case01 is passed");
    System.out.println("End of  test case1");
    
     }
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}