package rahulpracticeselenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderE2ETest {

	//UserName- 123iamrajat@gmail.com, Password= P1ssword

	@Test
	public void placeOrder() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client");

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("userEmail")).sendKeys("123iamrajat@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("P1ssword");
		driver.findElement(By.id("login")).click();
		
	   driver.findElement(By.cssSelector("[class='card-body'] h5 b")).click();
		
		// Click Add to Cart button
		List<WebElement> allProducts = driver.findElements(By.cssSelector("[class='card-body']"));
//		WebElement prod = allProducts.stream()
//			.filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
//			.findFirst()
//			.orElse(null);
		allProducts.stream()
			.filter(product -> product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
			.findFirst()
			.ifPresent(product -> product.findElement(By.cssSelector(".card-body button:last-of-type")).click());

		// Wait for and verify the success message
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement toastMsg = wait.until(
			ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[aria-label='Product Added To Cart']"))
		);
		String successText = toastMsg.getText();
		System.out.println("Success Message: " + successText);
		Assert.assertTrue(successText.contains("Product Added To Cart"), "Success message not found!");

		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

		System.out.println("Place Order E2E Test:: PASSED");
		// Optionally, close the browser
//		driver.quit();
	}
}