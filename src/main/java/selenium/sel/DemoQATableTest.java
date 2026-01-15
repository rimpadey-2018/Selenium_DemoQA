package selenium.sel;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class DemoQATableTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/webtables");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");


        List<WebElement> rowsBefore = driver.findElements(By.xpath("//div[@class='rt-tr -odd'] | //div[@class='rt-tr -even']"));
        int countBefore = rowsBefore.size();
        System.out.println("Rows before adding: " + countBefore);

        driver.findElement(By.id("addNewRecordButton")).click();

        driver.findElement(By.id("firstName")).sendKeys("Rimpa");
        driver.findElement(By.id("lastName")).sendKeys("Dey");
        driver.findElement(By.id("userEmail")).sendKeys("rimpa@test.com");
        driver.findElement(By.id("age")).sendKeys("24");
        driver.findElement(By.id("salary")).sendKeys("50000");
        driver.findElement(By.id("department")).sendKeys("QA");

        driver.findElement(By.id("submit")).click();

     
        List<WebElement> rowsAfter = driver.findElements(By.xpath("//div[@class='rt-tr -odd'] | //div[@class='rt-tr -even']"));
        int countAfter = rowsAfter.size();

        if (countAfter == countBefore + 1) {
            System.out.println("Row added successfully");
        }

       Thread.sleep(5000);
        WebElement editButton = driver.findElement(
                By.xpath("//div[text()='Rimpa']/ancestor::div[@class='rt-tr-group']//span[@title='Edit']")
        );
        editButton.click();

        WebElement ageField = driver.findElement(By.id("age"));
        ageField.clear();
        ageField.sendKeys("25");
        driver.findElement(By.id("submit")).click();

        
        WebElement updatedAge = driver.findElement(
                By.xpath("//div[text()='Rimpa']/following-sibling::div[text()='25']")
        );

        if (updatedAge.isDisplayed()) {
            System.out.println("Age updated successfully");
        }

        driver.quit();
    }
}
