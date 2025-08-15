import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.UUID;

public class RegistrationFlow {

    WebDriver driver;

    @BeforeMethod
    public void flowTest(){

        //Open the chrome browser
        driver = new ChromeDriver();
        driver.get("https://automationexercise.com");
    }

    @Test
    public void signupTest() {
        //Click on Signup/Login
        WebElement signupLogin = driver.findElement(By.linkText("Signup / Login"));
        signupLogin.click();

        //Enter name and unique email
        String uniqueEmail = "test" + UUID.randomUUID() + "@mail.com";
        driver.findElement(By.name("name")).sendKeys("Test User");
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys(uniqueEmail);
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

        //Fill account details
        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("days")).sendKeys("1");
        driver.findElement(By.id("months")).sendKeys("January");
        driver.findElement(By.id("years")).sendKeys("2000");

        driver.findElement(By.id("first_name")).sendKeys("Test");
        driver.findElement(By.id("last_name")).sendKeys("User");
        driver.findElement(By.id("address1")).sendKeys("Homagama Street");
        driver.findElement(By.id("country")).sendKeys("Sri Lanka");
        driver.findElement(By.id("state")).sendKeys("Nugegoda");
        driver.findElement(By.id("city")).sendKeys("Colombo");
        driver.findElement(By.id("zipcode")).sendKeys("00100");
        driver.findElement(By.id("mobile_number")).sendKeys("0712345678");

        //Create account
        driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();

        //Validate account creation
        String confirmation = driver.findElement(By.xpath("//b[text()='Account Created!']")).getText();
        System.out.println("Confirmation Message: " + confirmation);
    }


}
