package rahulmishrapractice1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class StandAloneTest {

	@Test
	public void standAloneTest() {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://rahulshettyacademy.com/client/");
		
		driver.findElement(By.id("userEmail")).sendKeys("123iamrajat@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("P1ssword");
		driver.findElement(By.id("login")).click();
		
		//Wait for home page to load
		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("[class='fa fa-home']"))));
		
	List<WebElement> list= 	driver.findElements(By.cssSelector("[class='card-body']"));
	list.stream().filter(product->product.findElement(By.tagName("b")).getText().equals("ZARA COAT 3")).findFirst().ifPresent(product->product.findElement(By.cssSelector(".card-body button:last-of-type")).click());
		
	}
}
