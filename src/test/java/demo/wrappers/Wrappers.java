package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
     ChromeDriver driver;
   public Wrappers(ChromeDriver driver){
    this.driver= driver;
   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   }

    public void navigateTo(String url){
        driver.get(url); // Navigetes to url
    }
public void fill1stTextBox(String Name) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       wait.until( ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='text'])[1]")));
 driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys(Name);
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@type='text'])[1]")));
// enters the name
    
}
public void fill2ndTextBox(String Reason) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    driver.findElement(By.xpath("//textarea[@aria-label='Your answer']")).sendKeys(Reason);
      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@aria-label='Your answer']")));

}

public void experience() throws InterruptedException{
    driver.findElement(By.xpath("(//div[@class='AB7Lab Id5V1'])[1]")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='AB7Lab Id5V1'])[1]")));

}

public void course(){
    driver.findElement(By.xpath("(//div[@class='uHMk6b fsHoPb'])[1]")).click();
     driver.findElement(By.xpath("(//div[@class='uHMk6b fsHoPb'])[2]")).click();

    driver.findElement(By.xpath("(//div[@class='uHMk6b fsHoPb'])[4]")).click();

}
public void adressed() throws InterruptedException{

    driver.findElement(By.xpath("//span[text()='Choose']")).click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//span[text()='Ms'])[2]")));
     driver.findElement(By.xpath("(//span[text()='Ms'])[2]")).click();
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text()='Ms'])[2]"))).click();
}


public void selectDate(String date){
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    driver.findElement(By.xpath("//input[@type='date']")).sendKeys(date);
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='date']")));

}
public void enterTime(String hour, String minutes) throws InterruptedException{

 driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys(hour);
driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys(minutes);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@aria-label='Hour']")));


}

public String submit(){
    driver.findElement(By.xpath("//span[text()='Submit']")).click();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']")));
String msg=     driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']")).getText();

return msg;
}
}





