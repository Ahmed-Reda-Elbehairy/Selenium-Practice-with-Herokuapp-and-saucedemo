import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class PriorityAndDependency {
    WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

    }

    //@Test(priority = 1)
    //@Ignore
    @Test(groups = "LoginFunc")
    public void loginTC() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.className("radius")).click();
        String actualMsg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(actualMsg.contains("You logged into a secure area!"), "Login Failed");
        driver.findElement(By.className("button")).click();
        //throw new RuntimeException();
    }

    @Test(groups = "invLoginFunc")
    public void inValidLoginTC() {
        driver.findElement(By.id("username")).sendKeys("Ahmed");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.className("radius")).click();
        String actualMsg = driver.findElement(By.id("flash")).getText();
        Assert.assertTrue(actualMsg.contains("You logged into a secure area!"), "Login Failed");
        //throw new RuntimeException();
    }

    //@Test(priority = 2)
   /* @Test(dependsOnMethods = "loginTC", alwaysRun = true)
    public void logoutTC() {
        driver.findElement(By.className("button")).click();
        Assert.assertTrue(driver.findElement(By.id("flash")).getText().contains("You logged out of the secure area!"));
    }*/

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}
